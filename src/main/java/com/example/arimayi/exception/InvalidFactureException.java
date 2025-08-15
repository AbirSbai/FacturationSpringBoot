package com.example.arimayi.exception;

public class InvalidFactureException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidFactureException(String message) {
        super(message);
    }
}
