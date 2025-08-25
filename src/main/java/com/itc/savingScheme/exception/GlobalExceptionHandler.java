package com.itc.savingScheme.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * GlobalExceptionHandler handles exceptions thrown by the application.
 * It provides custom responses for different types of exceptions.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles RuntimeExceptions thrown by the application.
     * @param ex
     * @return ResponseEntity with a bad request status and error message
     * This method catches all RuntimeExceptions and returns a bad request response
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleRuntimeException(RuntimeException ex) {
        return ResponseEntity
                .badRequest()
                .body(Map.of("error", ex.getMessage()));
    }

    /**
     * Handles IllegalArgumentExceptions thrown by the application.
     * @param ex
     * @return ResponseEntity with a bad request status and error message
     * This method catches all IllegalArgumentExceptions and returns a bad request response
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> handleAccessDenied(AccessDeniedException ex) {
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(Map.of("error", "You are not allowed to access this resource"));
    }

    /**
     * Handles IllegalArgumentExceptions thrown by the application.
     * @param ex
     * @return ResponseEntity with a bad request status and error message
     * This method catches all IllegalArgumentExceptions and returns a bad request response
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneric(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Something went wrong, please try again later"));
    }
}