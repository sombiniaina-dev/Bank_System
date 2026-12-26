package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Customer;
import com.sombiniaina.project.repository.model.JCustomer;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

  private final AppUserMapper appUserMapper;

  public CustomerMapper(AppUserMapper appUserMapper) {
    this.appUserMapper = appUserMapper;
  }

  public List<Customer> toModel(List<JCustomer> jCustomers) {
    return jCustomers.stream().map(this::toModel).toList();
  }

  public Customer toModel(JCustomer jCustomer) {
    return Customer.builder()
        .id(jCustomer.getId())
        .user(jCustomer.getUser() == null ? null : appUserMapper.toModel(jCustomer.getUser()))
        .firstName(jCustomer.getFirstName())
        .lastName(jCustomer.getLastName())
        .build();
  }

  public List<JCustomer> toEntity(List<Customer> customers) {
    return customers.stream().map(this::toEntity).toList();
  }

  public JCustomer toEntity(Customer customer) {
    return JCustomer.builder()
        .id(customer.id())
        .firstName(customer.firstName())
        .lastName(customer.lastName())
        .build();
  }
}
