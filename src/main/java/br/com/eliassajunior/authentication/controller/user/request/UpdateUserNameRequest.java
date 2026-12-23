package br.com.eliassajunior.authentication.controller.user.request;

import br.com.eliassajunior.authentication.service.user.input.UpdateUserNameInput;
import jakarta.validation.constraints.Size;

public record UpdateUserNameRequest(@Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters.")
                                    String name
) {

  public UpdateUserNameInput toInput() {
    return new UpdateUserNameInput(name);
  }
}
