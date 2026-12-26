package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<JCustomer, UUID> {}
