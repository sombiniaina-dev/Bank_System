package com.sombiniaina.project.repository;

import com.sombiniaina.project.repository.model.JAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AccountRepository extends JpaRepository<JAccount, UUID> {}
