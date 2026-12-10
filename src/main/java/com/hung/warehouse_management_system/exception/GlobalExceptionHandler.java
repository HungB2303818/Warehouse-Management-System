package com.hung.warehouse_management_system.exception;

import com.hung.warehouse_management_system.exception.custom.DuplicateResourceException;
import com.hung.warehouse_management_system.exception.custom.MediaNotConfiguredException;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){
        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now().toString(),
                404,
                "Not found",
                ex.getMessage()
        );
        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateResourceException ex){
        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now().toString(),
                409,
                "Duplicated resources",
                ex.getMessage()
        );
        return ResponseEntity.status(409).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(IllegalArgumentException ex) {
        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now().toString(),
                400,
                "Bad request",
                ex.getMessage()
        );
        return ResponseEntity.status(400).body(error);
    }

    @ExceptionHandler(MediaNotConfiguredException.class)
    public ResponseEntity<ErrorResponse> handleMediaUnavailable(MediaNotConfiguredException ex) {
        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now().toString(),
                503,
                "Media service unavailable",
                ex.getMessage()
        );
        return ResponseEntity.status(503).body(error);
    }
}
