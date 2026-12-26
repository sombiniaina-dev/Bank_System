package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JAgency;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgencyRepository extends JpaRepository<JAgency, UUID> {
  Optional<JAgency> findByCode(String code);

  List<JAgency> findByActiveTrue();
}
