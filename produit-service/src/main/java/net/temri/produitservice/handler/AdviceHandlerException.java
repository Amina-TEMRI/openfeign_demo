package net.temri.produitservice.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AdviceHandlerException {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleProductNotFoundException(RuntimeException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ErrorResponse.create(ex, HttpStatus.NOT_FOUND,"le produit n'existe pas sur notre stock"));
    }
}
