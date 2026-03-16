package com.pesopro.app.exceptions;

public class UsuarioInativoException extends RuntimeException {
    public UsuarioInativoException() {
        super("Usuário inativo");
    }
}
