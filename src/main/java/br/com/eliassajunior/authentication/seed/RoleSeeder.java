package br.com.eliassajunior.authentication.seed;

import br.com.eliassajunior.authentication.entity.Role;
import br.com.eliassajunior.authentication.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleSeeder implements CommandLineRunner {

  private final RoleRepository roleRepository;

  @Override
  public @NullMarked void run(String... args) {
    this.createRole("ROLE_ADMIN");
    this.createRole("ROLE_USER");
  }

  private void createRole(String name) {
    if (this.roleRepository.existsByName(name)) {
      return;
    }
    this.roleRepository.save(Role.create(name));
  }
}
