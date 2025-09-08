package com.example.WorkoutTrackerApp.exception;

import com.example.WorkoutTrackerApp.model.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ErrorDto buildErrorDTO(String message, HttpStatus status) {
        return ErrorDto.builder().successStatus(false).httpStatus(status).message(message).build();
    }

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ErrorDto> appExceptionHandler(ApplicationException ex) {
        String message = ex.getMessage();
        HttpStatus httpStatus = ex.getStatus();
        ErrorDto errorDTO = buildErrorDTO(message, httpStatus);
        return new ResponseEntity<>(errorDTO, httpStatus);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorDto> handleMissingServletRequestParameterException(
            MissingServletRequestParameterException ex) {
        String message = "Required parameter '" + ex.getParameterName() + "' is missing.";
        HttpStatus statusCode = HttpStatus.BAD_REQUEST;
        ErrorDto errorDTO = buildErrorDTO(message, statusCode);
        return new ResponseEntity<>(errorDTO, statusCode);
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorDto> handleNullPointerException(NullPointerException ex){
        String message = ex.getLocalizedMessage();
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ErrorDto errorDto = buildErrorDTO(message, status);
        return new ResponseEntity<>(errorDto, status);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    // Handles incorrect username/password exceptions.
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorDto> handleBadCredentialsException(BadCredentialsException ex) {
        String message = "Invalid email or password.";
        HttpStatus status = HttpStatus.UNAUTHORIZED;
        ErrorDto errorDto = buildErrorDTO(message, status);
        return new ResponseEntity<>(errorDto, status);
    }

    // Handles access denied exceptions for unauthorized users.
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorDto> handleAccessDeniedException(AccessDeniedException ex) {
        String message = "You do not have permission to access this resource.";
        HttpStatus status = HttpStatus.FORBIDDEN;
        ErrorDto errorDto = buildErrorDTO(message, status);
        return new ResponseEntity<>(errorDto, status);
    }
}
