package com.sombiniaina.project.repository;

import com.sombiniaina.project.model.Role;
import com.sombiniaina.project.repository.model.JAppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AppUserRepository extends JpaRepository<JAppUser, UUID> {
    Optional<JAppUser> findByEmail(String email);

    boolean existsByRole(Role role);
}
