package io.global.wallet.global_wallet_api.infrastructure.web.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBusinessErrors(IllegalArgumentException ex) {
        // Em vez de um erro 500 feio, devolvemos um 400 (Bad Request) com a mensagem real
        return ResponseEntity.status(400).body("Business Error: " + ex.getMessage());
    }
}