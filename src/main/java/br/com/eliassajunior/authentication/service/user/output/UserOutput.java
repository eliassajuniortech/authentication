package br.com.eliassajunior.authentication.service.user.output;

import br.com.eliassajunior.authentication.entity.User;

import java.time.Instant;
import java.util.UUID;

public record UserOutput(UUID id, String name, String email, Instant createdAt, Instant updatedAt) {

  public static UserOutput from(User saved) {
    return new UserOutput(saved.getId(), saved.getName(), saved.getEmail(), saved.getCreatedAt(), saved.getUpdatedAt());
  }
}
