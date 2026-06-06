package com.clinica.dominio.excecao;

public class VeterinarioIndisponivelException extends RuntimeException {
    public VeterinarioIndisponivelException(String message) {
        super(message);
    }
}