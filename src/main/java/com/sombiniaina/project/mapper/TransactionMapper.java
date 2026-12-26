package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Transaction;
import com.sombiniaina.project.repository.model.JTransaction;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class TransactionMapper {

    private final AccountMapper accountMapper;

    public List<Transaction> toModel(List<JTransaction> jTransactions) {
        return jTransactions.stream().map(this::toModel).toList();
    }

    public Transaction toModel(JTransaction jTransaction) {
        return Transaction.builder()
                .id(jTransaction.getId())
                .type(jTransaction.getType())
                .amount(jTransaction.getAmount())
                .sourceAccount(accountMapper.toModel(jTransaction.getSourceAccount()))
                .destinationAccount(accountMapper.toModel(jTransaction.getDestinationAccount()))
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
                .sourceAccount(accountMapper.toEntity(transaction.sourceAccount()))
                .destinationAccount(accountMapper.toEntity(transaction.destinationAccount()))
                .status(transaction.status())
                .reference(transaction.reference())
                .date(transaction.date())
                .build();
    }
}
