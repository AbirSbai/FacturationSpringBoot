package com.example.arimayi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ClientExceptionController {
    @ExceptionHandler(value = ClientNotFoundException.class)
    public ResponseEntity<Object> exception (ClientNotFoundException exception) {
        return new ResponseEntity<>("client not found", HttpStatus.NOT_FOUND);
    }
}
