package com.sombiniaina.project.repository.model;

import com.sombiniaina.project.model.TransactionStatus;
import com.sombiniaina.project.model.TransactionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "transaction")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JTransaction {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Enumerated(EnumType.STRING)
  @NotNull
  @Column(nullable = false)
  private TransactionType type;

  @NotNull
  @Positive
  @Column(nullable = false)
  private BigDecimal amount;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "source_account_id")
  private JAccount sourceAccount;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "destination_account_id")
  private JAccount destinationAccount;

  @Enumerated(EnumType.STRING)
  @NotNull
  @Column(nullable = false)
  private TransactionStatus status;

  @Column(nullable = false, unique = true)
  @NotBlank
  private String reference;

  @NotNull
  @Column(nullable = false)
  private Instant date;
}
