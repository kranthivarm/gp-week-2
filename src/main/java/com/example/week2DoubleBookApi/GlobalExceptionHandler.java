package com.example.week2DoubleBookApi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<?> handleBusinessError(Exception e) {
//        return ResponseEntity
//                .status(HttpStatus.UNPROCESSABLE_ENTITY)
//                .body(e.getMessage());

        return ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_CONTENT) // Use UNPROCESSABLE_CONTENT
                .body(e.getMessage());
    }
}
