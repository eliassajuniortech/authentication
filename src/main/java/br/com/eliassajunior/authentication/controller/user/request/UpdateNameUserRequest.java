package br.com.eliassajunior.authentication.controller.user.request;

import br.com.eliassajunior.authentication.service.user.input.UpdateNameUserInput;
import jakarta.validation.constraints.Size;

public record UpdateNameUserRequest(@Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters.")
                                    String name
) {

  public UpdateNameUserInput toInput() {
    return new UpdateNameUserInput(name);
  }
}
