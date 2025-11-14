package com.nimbleways.springboilerplate.infrastructure.adapters.in.rest.exceptions;

import com.nimbleways.springboilerplate.domain.exceptions.OrderNotFoundException;
import com.nimbleways.springboilerplate.domain.exceptions.ProductHandlerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class RestExceptionsHandler {
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<RestError> handleOrderNotFoundException(OrderNotFoundException ex) {
        RestError error = new RestError(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(ProductHandlerNotFoundException.class)
    public ResponseEntity<RestError> handleProductHandlerNotFoundException(ProductHandlerNotFoundException ex) {
        RestError error = new RestError(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
