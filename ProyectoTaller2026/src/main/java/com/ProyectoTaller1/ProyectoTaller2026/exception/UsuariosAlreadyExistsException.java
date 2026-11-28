package com.ProyectoTaller1.ProyectoTaller2026.exception;

public class UsuariosAlreadyExistsException extends RuntimeException {
	private String message;

    public UsuariosAlreadyExistsException() {}

    public UsuariosAlreadyExistsException(String msg) {
        super(msg);
        this.message = msg;
    }
}
