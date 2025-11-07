package com.backend.helpup.exceptions;

public class PermissionException extends RuntimeException {
    public PermissionException() {
        super("Você não tem permissão para acessar!");
    }
}
