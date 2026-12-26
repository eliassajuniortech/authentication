package br.com.eliassajunior.authentication.controller.auth.request;

import br.com.eliassajunior.authentication.service.auth.input.LoginInput;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(@NotBlank(message = "Email is required.")
                           @Email(message = "Email is invalid.")
                           String email,

                           @NotBlank(message = "Password is required.")
                           String password
) {

  public LoginInput toInput() {
    return new LoginInput(email, password);
  }
}
