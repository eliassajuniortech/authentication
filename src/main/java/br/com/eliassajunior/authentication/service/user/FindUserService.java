package br.com.eliassajunior.authentication.service.user;

import br.com.eliassajunior.authentication.repository.UserRepository;
import br.com.eliassajunior.authentication.service.user.exception.UserNotFoundException;
import br.com.eliassajunior.authentication.service.user.output.UserOutput;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FindUserService {

  private final UserRepository userRepository;

  public UserOutput execute(String id) {
    return this.userRepository.findById(UUID.fromString(id)).map(UserOutput::from)
            .orElseThrow(
                    () -> new UserNotFoundException("User not found.")
    );
  }
}
