package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Account;
import com.sombiniaina.project.repository.model.JAccount;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

  private final CustomerMapper customerMapper;

  public AccountMapper(CustomerMapper customerMapper) {
    this.customerMapper = customerMapper;
  }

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
        .customer(
            jAccount.getCustomer() == null ? null : customerMapper.toModel(jAccount.getCustomer()))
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
        .build();
  }
}
