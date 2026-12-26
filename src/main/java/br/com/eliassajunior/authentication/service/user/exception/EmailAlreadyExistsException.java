package br.com.eliassajunior.authentication.service.user.exception;

public class EmailAlreadyExistsException extends RuntimeException {

  public EmailAlreadyExistsException() {
    super("E-mail já está cadastrado!");
  }

  public EmailAlreadyExistsException(String message) {
    super(message);
  }
}
