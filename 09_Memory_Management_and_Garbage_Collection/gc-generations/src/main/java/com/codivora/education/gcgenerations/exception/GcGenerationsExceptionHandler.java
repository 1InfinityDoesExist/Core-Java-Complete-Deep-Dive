package com.codivora.education.gcgenerations.exception;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GcGenerationsExceptionHandler {
  @ExceptionHandler(InvalidAllocationRequestException.class)
  public ResponseEntity<Map<String, Object>> handleInvalidAllocation(
      InvalidAllocationRequestException exception) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(
            Map.of(
                "timestamp", Instant.now(),
                "status", HttpStatus.BAD_REQUEST.value(),
                "error", exception.getMessage()));
  }
}
