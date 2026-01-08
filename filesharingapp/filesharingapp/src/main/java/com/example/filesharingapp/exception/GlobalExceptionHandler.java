package com.example.filesharingapp.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(FileNotFoundException.class)
    public ResponseEntity<?> handlerFileNotFoundException(FileNotFoundException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
