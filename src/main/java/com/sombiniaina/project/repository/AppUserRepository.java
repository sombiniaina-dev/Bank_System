package com.sombiniaina.project.repository;

import com.sombiniaina.project.model.Role;
import com.sombiniaina.project.repository.model.JAppUser;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppUserRepository extends JpaRepository<JAppUser, UUID> {
  Optional<JAppUser> findByEmail(String email);

  boolean existsByRole(Role role);
}
