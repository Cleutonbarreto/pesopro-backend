package com.pesopro.app.services;

import com.pesopro.app.dto.LoginDTO;
import com.pesopro.app.dto.UsuarioCadastroDTO;
import com.pesopro.app.dto.UsuarioResponseDTO;
import com.pesopro.app.entities.Usuario;
import com.pesopro.app.exceptions.CredenciaisInvalidasException;
import com.pesopro.app.exceptions.EmailJaCadastradoException;
import com.pesopro.app.exceptions.UsuarioInativoException;
import com.pesopro.app.repositories.UsuarioRepository;
import com.pesopro.app.security.jwt.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder,
                          AuthenticationManager authenticationManager,
                          JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public Usuario cadastrar(UsuarioCadastroDTO dto) {

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new EmailJaCadastradoException();
        }

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setAtivo(true);

        return usuarioRepository.save(usuario);
    }

    public UsuarioResponseDTO login(LoginDTO dto) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            dto.getEmail(),
                            dto.getSenha()
                    )
            );
        } catch (Exception e) {
            throw new CredenciaisInvalidasException();
        }

        Usuario usuario = usuarioRepository
                .findByEmail(dto.getEmail())
                .orElseThrow();

        if (!usuario.getAtivo()) {
            throw new UsuarioInativoException();
        }

        String token = jwtService.gerarToken(usuario.getEmail());

        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                token
        );
    }
}