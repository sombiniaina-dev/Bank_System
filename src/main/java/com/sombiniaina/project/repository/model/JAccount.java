package com.sombiniaina.project.repository.model;

import com.sombiniaina.project.model.AccountStatus;
import com.sombiniaina.project.model.AccountType;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "account")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JAccount {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private AccountType type;

  @DecimalMin("0.00")
  @Column(nullable = false)
  @Builder.Default
  private BigDecimal balance = BigDecimal.ZERO;

  @NotBlank
  @Column(nullable = false)
  private String currency;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private AccountStatus status;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "customer_id", nullable = false)
  private JCustomer customer;

  private Instant deletedAt;
}
