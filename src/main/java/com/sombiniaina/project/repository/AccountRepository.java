package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JAccount;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<JAccount, UUID> {
  List<JAccount> findByCustomerId(UUID customerId);

  List<JAccount> findByCustomerIdAndDeletedAtIsNull(UUID customerId);
}
