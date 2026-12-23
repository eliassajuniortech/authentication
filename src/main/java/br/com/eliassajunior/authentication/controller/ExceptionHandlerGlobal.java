package br.com.eliassajunior.authentication.controller;

import br.com.eliassajunior.authentication.service.user.exception.EmailAlreadyExistsException;
import br.com.eliassajunior.authentication.service.user.exception.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ExceptionHandlerGlobal {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<MethodArgumentNotValidResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
    Map<String, String> errors = new HashMap<>();

    exception.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MethodArgumentNotValidResponse(errors));
  }

  @ExceptionHandler(EmailAlreadyExistsException.class)
  public ResponseEntity<ExceptionResponse> handleEmailAlreadyExistsException(EmailAlreadyExistsException exception) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(new ExceptionResponse(ErrorCode.EMAIL_ALREADY_EXISTS, exception.getMessage()));
  }

  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<ExceptionResponse> handleUserNotFoundException(UserNotFoundException exception) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ExceptionResponse(ErrorCode.USER_NOT_FOUND, exception.getMessage()));
  }
}
