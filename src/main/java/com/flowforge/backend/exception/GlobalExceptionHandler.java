package com.flowforge.backend.exception;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.flowforge.backend.model.JobType;

import tools.jackson.databind.exc.InvalidFormatException;

@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(UserAlreadyExistsException.class)
        public ResponseEntity<Map<String, Object>> handleUserAlreadyExists(
                        UserAlreadyExistsException exception) {

                Map<String, Object> response = Map.of(
                                "status", 409,
                                "error", "Conflict",
                                "message", exception.getMessage());

                return ResponseEntity
                                .status(HttpStatus.CONFLICT)
                                .body(response);
        }

        @ExceptionHandler(JobNotFoundException.class)
        public ResponseEntity<Map<String, Object>> handleJobNotFound(
                        JobNotFoundException exception) {
                Map<String, Object> response = Map.of(
                                "status", 404,
                                "error", "Not Found",
                                "message", exception.getMessage());

                return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body(response);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, Object>> handleValidationErrors(
                        MethodArgumentNotValidException exception) {
                Map<String, String> errors = new HashMap<>();

                exception.getBindingResult()
                                .getFieldErrors()
                                .forEach(error -> {
                                        errors.put(
                                                        error.getField(),
                                                        error.getDefaultMessage());
                                });

                Map<String, Object> response = Map.of(
                                "status", 400,
                                "error", "Bad Request",
                                "message", "Validation failed",
                                "errors", errors);

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(response);
        }

        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<Map<String, Object>> handleInvalidRequestBody(
                        HttpMessageNotReadableException exception) {

                Throwable cause = exception.getMostSpecificCause();

                String message = "Invalid request body";

                if (cause instanceof InvalidFormatException invalidFormat) {

                        if (JobType.class.equals(invalidFormat.getTargetType())) {

                                message = "Invalid job type. Allowed values are: "
                                                + Arrays.toString(JobType.values());
                        }
                }

                Map<String, Object> response = Map.of(
                                "status", 400,
                                "error", "Bad Request",
                                "message", message);

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(response);
        }

        @ExceptionHandler(InvalidJobStatusException.class)
        public ResponseEntity<Map<String, Object>> handleInvalidJobStatus(
                        InvalidJobStatusException exception) {
                Map<String, Object> response = Map.of(
                                "status", 409,
                                "error", "Conflict",
                                "message", exception.getMessage());

                return ResponseEntity
                                .status(HttpStatus.CONFLICT)
                                .body(response);
        }
}