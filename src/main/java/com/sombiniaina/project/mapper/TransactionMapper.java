package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Transaction;
import com.sombiniaina.project.repository.model.JTransaction;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

  private final AccountMapper accountMapper;

  public TransactionMapper(AccountMapper accountMapper) {
    this.accountMapper = accountMapper;
  }

  public List<Transaction> toModel(List<JTransaction> jTransactions) {
    return jTransactions.stream().map(this::toModel).toList();
  }

  public Transaction toModel(JTransaction jTransaction) {
    return Transaction.builder()
        .id(jTransaction.getId())
        .type(jTransaction.getType())
        .amount(jTransaction.getAmount())
        .sourceAccount(
            jTransaction.getSourceAccount() == null
                ? null
                : accountMapper.toModel(jTransaction.getSourceAccount()))
        .destinationAccount(
            jTransaction.getDestinationAccount() == null
                ? null
                : accountMapper.toModel(jTransaction.getDestinationAccount()))
        .status(jTransaction.getStatus())
        .reference(jTransaction.getReference())
        .date(jTransaction.getDate())
        .build();
  }

  public List<JTransaction> toEntity(List<Transaction> transactions) {
    return transactions.stream().map(this::toEntity).toList();
  }

  public JTransaction toEntity(Transaction transaction) {
    return JTransaction.builder()
        .id(transaction.id())
        .type(transaction.type())
        .amount(transaction.amount())
        .status(transaction.status())
        .reference(transaction.reference())
        .date(transaction.date())
        .build();
  }
}
