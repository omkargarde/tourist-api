package com.example.spring_rest_2.demo.advice;

import com.example.spring_rest_2.demo.exception.TouristNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = TouristErrorController.class)
public class TouristErrorController {

  @ExceptionHandler(TouristNotFoundException.class)
  public ResponseEntity<ErrorDetails> handleTouristNotFoundException(
      final TouristNotFoundException exception) {

    final ErrorDetails details = new ErrorDetails();

    details.setMessage(exception.getMessage());
    details.setStatusCode(404);
    details.setTimestamp(LocalDateTime.now());

    return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorDetails> handleException(
      final Exception exception, final HttpServletRequest request) throws Exception {

    final String path = request.getRequestURI();

    if (path.contains("/v3/api-docs") || path.contains("/swagger-ui")) {
      throw exception;
    }

    final ErrorDetails details = new ErrorDetails();

    details.setMessage("Some Problem Occurred");
    details.setStatusCode(404);
    details.setTimestamp(LocalDateTime.now());

    return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
  }
}
