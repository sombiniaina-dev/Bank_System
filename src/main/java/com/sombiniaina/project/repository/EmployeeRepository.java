package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JEmployee;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<JEmployee, UUID> {
  List<JEmployee> findByAgencyId(UUID agencyId);
}
