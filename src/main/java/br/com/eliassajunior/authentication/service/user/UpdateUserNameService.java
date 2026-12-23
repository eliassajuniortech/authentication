package br.com.eliassajunior.authentication.service.user;

import br.com.eliassajunior.authentication.repository.UserRepository;
import br.com.eliassajunior.authentication.service.user.exception.UserNotFoundException;
import br.com.eliassajunior.authentication.service.user.input.UpdateUserNameInput;
import br.com.eliassajunior.authentication.service.user.output.UserOutput;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateUserNameService {

  private final UserRepository userRepository;

  public UserOutput execute(String id, UpdateUserNameInput input) {
    var user = this.userRepository.findById(UUID.fromString(id)).orElseThrow(
            () -> new UserNotFoundException("User not found.")
    );

    var name = input.name() == null || input.name().isBlank() ? user.getName() : input.name();
    user.changeName(name);

    var updated = this.userRepository.save(user);

    return UserOutput.from(updated);
  }
}
