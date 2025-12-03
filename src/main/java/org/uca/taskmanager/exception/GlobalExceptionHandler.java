package org.uca.taskmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // TaskNotFoundException from task management (404)
    @ExceptionHandler(TaskNotFoundException.class)
    public ErrorResponse handleTaskNotFound(TaskNotFoundException ex) {
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
    }

    // Bad-request errors (e.g., division by zero, missing parameters)
    @ExceptionHandler({ResponseStatusException.class, IllegalArgumentException.class})
    public ErrorResponse handleBadRequest(Exception ex) {
        if (ex instanceof ResponseStatusException rse) {
            return new ErrorResponse(rse.getStatusCode().value(), rse.getReason());
        }
        return new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
    }

    // Any other unexpected exception → 500
    @ExceptionHandler(Exception.class)
    public ErrorResponse handleGenericException(Exception ex) {
        return new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred");
    }
}

// Simple POJO for consistent JSON error responses
record ErrorResponse(int status, String message) {}