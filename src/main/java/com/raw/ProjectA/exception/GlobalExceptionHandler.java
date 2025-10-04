package com.raw.ProjectA.exception;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomProjectException.class)
    public ResponseEntity<String> handleCustomProjectException(CustomProjectException ex) {
        // Log the exception details if needed
        // e.g., logger.error("CustomProjectException occurred: {}", ex.getMessage());

        // Create a response entity with the error message and status code
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Custom Exception thrown from GlobalExceptionHandler: " + ex.getMessage() + " with error code: " + ex.getErrorCode() + ". Please check the logs for more details.");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())

        );
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }


}
