package br.com.eliassajunior.authentication.service.user.output;

import br.com.eliassajunior.authentication.entity.User;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public record UserOutput(UUID id, String name, String email, Set<String> roles, Instant createdAt, Instant updatedAt) {

  public static UserOutput from(User saved) {
    return new UserOutput(
            saved.getId(),
            saved.getName(),
            saved.getEmail(),
            saved.getRoles()
                    .stream()
                    .map(role -> role.getName())
                    .collect(Collectors.toSet()),
            saved.getCreatedAt(),
            saved.getUpdatedAt()
    );
  }
}
