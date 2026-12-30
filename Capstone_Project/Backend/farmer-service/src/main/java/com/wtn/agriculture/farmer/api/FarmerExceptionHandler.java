package com.wtn.agriculture.farmer.api;

import java.time.Instant;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.wtn.agriculture.farmer.service.FarmerProfileAlreadyExistsException;
import com.wtn.agriculture.farmer.service.FarmerProfileNotFoundException;

@RestControllerAdvice
public class FarmerExceptionHandler {
    @ExceptionHandler(FarmerProfileNotFoundException.class)
    ResponseEntity<FarmerApiError> notFound(RuntimeException exception, HttpServletRequest request) {
        return error(HttpStatus.NOT_FOUND, exception.getMessage(), request);
    }
    @ExceptionHandler(FarmerProfileAlreadyExistsException.class)
    ResponseEntity<FarmerApiError> conflict(RuntimeException exception, HttpServletRequest request) {
        return error(HttpStatus.CONFLICT, exception.getMessage(), request);
    }
    @ExceptionHandler(AccessDeniedException.class)
    ResponseEntity<FarmerApiError> forbidden(AccessDeniedException exception, HttpServletRequest request) {
        return error(HttpStatus.FORBIDDEN, exception.getMessage(), request);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<FarmerApiError> invalid(MethodArgumentNotValidException exception, HttpServletRequest request) {
        String message = exception.getBindingResult().getFieldErrors().stream().map(e -> e.getField()+" "+e.getDefaultMessage()).distinct().sorted().collect(Collectors.joining("; "));
        return error(HttpStatus.BAD_REQUEST, message, request);
    }
    private static ResponseEntity<FarmerApiError> error(HttpStatus status, String message, HttpServletRequest request) {
        return ResponseEntity.status(status).body(new FarmerApiError(Instant.now(), status.value(), status.getReasonPhrase(), message, request.getRequestURI()));
    }
    record FarmerApiError(Instant timestamp, int status, String error, String message, String path) { }
}
