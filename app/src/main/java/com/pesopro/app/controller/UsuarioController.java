package com.pesopro.app.controller;

import com.pesopro.app.dto.LoginDTO;
import com.pesopro.app.dto.UsuarioCadastroDTO;
import com.pesopro.app.dto.UsuarioResponseDTO;
import com.pesopro.app.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> cadastrar(@RequestBody @Valid UsuarioCadastroDTO dto) {
        usuarioService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Usuário cadastrado com sucesso");
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioResponseDTO> login(
            @RequestBody @Valid LoginDTO dto) {

        UsuarioResponseDTO response = usuarioService.login(dto);
        return ResponseEntity.ok(response);
    }
}
