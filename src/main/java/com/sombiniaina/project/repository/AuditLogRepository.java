package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AuditLogRepository extends JpaRepository<JAuditLog, UUID> {
    Optional<JAuditLog> findByEmail(String email);
}
