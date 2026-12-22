package br.com.eliassajunior.authentication.repository;

import br.com.eliassajunior.authentication.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoleRepository extends JpaRepository<Role, UUID> {
  boolean existsByName(String name);

  Optional<Role> findRoleByName(String name);
}
