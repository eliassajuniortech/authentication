package br.com.eliassajunior.authentication.controller.user.request;

import br.com.eliassajunior.authentication.service.user.input.CreateUserInput;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(@NotBlank(message = "Name is required.")
                                @Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters.")
                                String name,

                                @NotBlank(message = "Email is required.")
                                @Email(message = "Email is invalid.")
                                String email,

                                @NotBlank(message = "Password is required.")
                                @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters.")
                                @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[.!@&?])[a-zA-Z0-9.!@&?]+$", message = "Password is not strong enough.")
                                String password
) {

  public CreateUserInput toInput() {
    return new CreateUserInput(name, email, password);
  }
}
