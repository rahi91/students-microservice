package com.example.fee.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<ApiError> handleNotFound(NotFoundException ex, HttpServletRequest req) {
    ApiError body = new ApiError(OffsetDateTime.now(), 404, "NOT_FOUND", req.getRequestURI(),
        Collections.singletonList(ex.getMessage()));
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
  }

  @ExceptionHandler(UpstreamServiceException.class)
  public ResponseEntity<ApiError> handleUpstream(UpstreamServiceException ex, HttpServletRequest req) {
    ApiError body = new ApiError(OffsetDateTime.now(), 503, "UPSTREAM_UNAVAILABLE", req.getRequestURI(),
        Collections.singletonList(ex.getMessage()));
    return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
    List<String> details = new ArrayList<String>();
    for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
      details.add(fe.getField() + ": " + fe.getDefaultMessage());
    }
    ApiError body = new ApiError(OffsetDateTime.now(), 400, "VALIDATION_ERROR", req.getRequestURI(), details);
    return ResponseEntity.badRequest().body(body);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest req) {
    ApiError body = new ApiError(OffsetDateTime.now(), 500, "INTERNAL_ERROR", req.getRequestURI(),
        Collections.singletonList("Unexpected error"));
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
  }
}
