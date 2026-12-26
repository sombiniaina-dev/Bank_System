package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JBeneficiary;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BeneficiaryRepository extends JpaRepository<JBeneficiary, UUID> {
  List<JBeneficiary> findByOwnerId(UUID ownerId);

  List<JBeneficiary> findByBeneficiaryAccountId(UUID beneficiaryAccountId);
}
