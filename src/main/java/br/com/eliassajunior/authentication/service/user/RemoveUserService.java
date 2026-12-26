package br.com.eliassajunior.authentication.service.user;

import br.com.eliassajunior.authentication.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RemoveUserService {

  private final UserRepository userRepository;

  @Transactional
  public void execute(UUID id) {
    this.userRepository.deleteById(id);
  }
}
