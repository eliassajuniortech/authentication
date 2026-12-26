package br.com.eliassajunior.authentication.controller.user.response;

import br.com.eliassajunior.authentication.service.user.output.UserOutput;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(UUID id, String name, String email, Instant createdAt, Instant updatedAt) {

  public static UserResponse from(UserOutput output) {
    return new UserResponse(output.id(), output.name(), output.email(), output.createdAt(), output.updatedAt());
  }
}
