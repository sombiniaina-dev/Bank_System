package com.sombiniaina.project.repository.model;

import com.sombiniaina.project.model.AuditAction;
import com.sombiniaina.project.model.EntityType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import org.hibernate.annotations.CreationTimestamp;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "audit_log")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JAuditLog {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @CreationTimestamp
  @Column(nullable = false)
  private Instant createdAt;

  private UUID actorId;

  @Email
  @Column(nullable = false)
  private String actorEmail;

  @Enumerated(EnumType.STRING)
  @NotNull
  @Column(nullable = false)
  private AuditAction action;

  @Enumerated(EnumType.STRING)
  @NotNull
  @Column(nullable = false)
  private EntityType entityType;

  private UUID entityId;

  private String details;
}
