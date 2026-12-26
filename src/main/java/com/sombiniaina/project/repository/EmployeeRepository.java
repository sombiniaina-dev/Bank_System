package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<JEmployee, UUID> {
}
