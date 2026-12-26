package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.AuditLog;
import com.sombiniaina.project.repository.model.JAuditLog;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AuditLogMapper {
    public List<AuditLog> toModel(List<JAuditLog> jAuditLogs) {
        return jAuditLogs.stream().map(this::toModel).toList();
    }

    public AuditLog toModel(JAuditLog jAuditLog) {
        return AuditLog.builder()
                .id(jAuditLog.getId())
                .createdAt(jAuditLog.getCreatedAt())
                .actorEmail(jAuditLog.getActorEmail())
                .action(jAuditLog.getAction())
                .entityType(jAuditLog.getEntityType())
                .entityId(jAuditLog.getEntityId())
                .details(jAuditLog.getDetails())
                .build();
    }

    public List<JAuditLog> toEntity(List<AuditLog> auditLogs) {
        return auditLogs.stream().map(this::toEntity).toList();
    }

    public JAuditLog toEntity(AuditLog auditLog) {
        return JAuditLog.builder()
                .id(auditLog.id())
                .createdAt(auditLog.createdAt())
                .actorId(auditLog.actorId())
                .actorEmail(auditLog.actorEmail())
                .action(auditLog.action())
                .entityType(auditLog.entityType())
                .entityId(auditLog.entityId())
                .details(auditLog.details())
                .build();
    }
}
