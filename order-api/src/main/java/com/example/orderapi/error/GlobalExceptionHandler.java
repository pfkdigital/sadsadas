package com.example.orderapi.error;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> fields = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fields.put(error.getField(), error.getDefaultMessage());
        }
        log.warn("Validation failed for request. Invalid fields: {}", fields);
        ApiError apiError = ApiError.builder().message("Validation failed").status(400).timestamp(Instant.now()).fields(fields).build();
        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex) {
        log.error("Unhandled exception occurred: {} - {}", ex.getClass().getSimpleName(), ex.getMessage(), ex);
        ApiError apiError = ApiError.builder().message(ex.getMessage()).status(500).timestamp(Instant.now()).build();
        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(EventPublisherException.class)
    public ResponseEntity<?> handleEventPublisherException(EventPublisherException ex) {
        log.error("Event publishing failed: {} - Order was saved but event notification failed",
                ex.getMessage(), ex);
        ApiError apiError = ApiError.builder().message(ex.getMessage()).status(500).timestamp(Instant.now()).build();

        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
