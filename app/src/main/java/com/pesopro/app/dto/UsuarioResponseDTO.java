package com.pesopro.app.dto;

public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private String token;


    public UsuarioResponseDTO(Long id, String nome, String email, String token) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.token = token;


    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getToken() {
        return token;
    }
}
