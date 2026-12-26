package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Account;
import com.sombiniaina.project.repository.model.JAccount;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class AccountMapper {

    private final CustomerMapper customerMapper;

    public List<Account> toModel(List<JAccount> jAccounts) {
        return jAccounts.stream().map(this::toModel).toList();
    }

    public Account toModel(JAccount jAccount) {
        return Account.builder()
                .id(jAccount.getId())
                .type(jAccount.getType())
                .balance(jAccount.getBalance())
                .currency(jAccount.getCurrency())
                .status(jAccount.getStatus())
                .customer(customerMapper.toModel(jAccount.getCustomer()))
                .build();
    }

    public List<JAccount> toEntity(List<Account> accounts) {
        return accounts.stream().map(this::toEntity).toList();
    }

    public JAccount toEntity(Account account) {
        return JAccount.builder()
                .id(account.id())
                .type(account.type())
                .balance(account.balance())
                .currency(account.currency())
                .status(account.status())
                .status(account.status())
                .customer(customerMapper.toEntity(account.customer()))
                .build();
    }
}
