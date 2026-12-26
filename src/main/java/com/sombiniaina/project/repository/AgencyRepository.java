package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JAgency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AgencyRepository extends JpaRepository<JAgency, UUID> {
    Optional<JAgency> findByCode(String code);
}
