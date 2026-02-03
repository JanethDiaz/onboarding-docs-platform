package com.acme.onboarding_docs_platform.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
    ApiError err = base(HttpStatus.BAD_REQUEST, "Validation failed", req.getRequestURI());
    err.setViolations(ex.getBindingResult().getFieldErrors().stream()
      .map(fe -> new ApiError.FieldViolation(fe.getField(), fe.getDefaultMessage()))
      .collect(Collectors.toList()));
    return ResponseEntity.badRequest().body(err);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest req) {
    ApiError err = base(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error", req.getRequestURI());
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
  }

  private ApiError base(HttpStatus status, String message, String path) {
    ApiError err = new ApiError();
    err.setStatus(status.value());
    err.setError(status.getReasonPhrase());
    err.setMessage(message);
    err.setPath(path);
    return err;
  }
}
