package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JTransaction;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<JTransaction, UUID> {
  Optional<JTransaction> findByReference(String reference);

  List<JTransaction> findBySourceAccountId(UUID sourceAccountId);

  List<JTransaction> findByDestinationAccountId(UUID destinationAccountId);

  @Query(
      "SELECT t FROM JTransaction t WHERE t.sourceAccount.id = :accountId OR"
          + " t.destinationAccount.id = :accountId ORDER BY t.date DESC")
  List<JTransaction> findByAccountId(@Param("accountId") UUID accountId);
}
