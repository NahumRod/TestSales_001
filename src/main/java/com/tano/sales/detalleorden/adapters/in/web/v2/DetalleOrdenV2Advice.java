package com.tano.sales.detalleorden.adapters.in.web.v2;

import com.tano.sales.detalleorden.domain.exceptions.DetalleOrdenNotFoundException;
import com.tano.sales.detalleorden.domain.exceptions.DetalleOrdenValidationException;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Order(org.springframework.core.Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice(assignableTypes = DetalleOrdenV2Controller.class)
public class DetalleOrdenV2Advice {

  @ExceptionHandler(DetalleOrdenNotFoundException.class)
  public ResponseEntity<ProblemDetail> handleNotFound(DetalleOrdenNotFoundException ex) {
    return problem(HttpStatus.NOT_FOUND, ex.getMessage());
  }

  @ExceptionHandler(DetalleOrdenValidationException.class)
  public ResponseEntity<ProblemDetail> handleValidation(DetalleOrdenValidationException ex) {
    return problem(HttpStatus.BAD_REQUEST, ex.getMessage());
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ProblemDetail> handleIllegalArgument(IllegalArgumentException ex) {
    return problem(HttpStatus.BAD_REQUEST, ex.getMessage());
  }

  private ResponseEntity<ProblemDetail> problem(HttpStatus status, String detail) {
    ProblemDetail body = ProblemDetail.forStatusAndDetail(status, detail);
    body.setTitle(status.getReasonPhrase());
    return ResponseEntity.status(status).contentType(MediaType.APPLICATION_PROBLEM_JSON).body(body);
  }
}
