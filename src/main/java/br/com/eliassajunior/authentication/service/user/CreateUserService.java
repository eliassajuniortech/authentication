package br.com.eliassajunior.authentication.service.user;

import br.com.eliassajunior.authentication.entity.Role;
import br.com.eliassajunior.authentication.entity.User;
import br.com.eliassajunior.authentication.repository.RoleRepository;
import br.com.eliassajunior.authentication.repository.UserRepository;
import br.com.eliassajunior.authentication.service.user.exception.EmailAlreadyExistsException;
import br.com.eliassajunior.authentication.service.user.input.CreateUserInput;
import br.com.eliassajunior.authentication.service.user.output.UserOutput;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUserService {

  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;

  public UserOutput execute(CreateUserInput input) {
    if (this.userRepository.existsByEmail(input.email())) {
      throw new EmailAlreadyExistsException("E-mail já está cadastrado.");
    }

    var password = this.passwordEncoder.encode(input.password());
    var user = User.create(input.name(), input.email(), password);

    var role = this.roleRepository.findRoleByName("ROLE_USER").orElse(Role.create("ROLE_USER"));
    user.setRoles(role);

    var saved = this.userRepository.save(user);

    return UserOutput.from(saved);
  }
}
