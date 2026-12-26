package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JBeneficiary;
import com.sombiniaina.project.repository.model.JCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface BeneficiaryRepository extends JpaRepository<JBeneficiary, UUID> {
    Optional<JBeneficiary> findByOwner(JCustomer owner);
}
