package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<JTransaction, UUID> {
    List<JTransaction> findTransactionsByReference(String reference);
}
