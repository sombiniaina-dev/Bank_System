package com.sombiniaina.project.repository;

import com.sombiniaina.project.model.EntityType;
import com.sombiniaina.project.repository.model.JAuditLog;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository extends JpaRepository<JAuditLog, UUID> {
  List<JAuditLog> findByActorEmail(String actorEmail);

  List<JAuditLog> findByActorId(UUID actorId);

  List<JAuditLog> findByEntityTypeAndEntityId(EntityType entityType, UUID entityId);
}
