package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Beneficiary;
import com.sombiniaina.project.repository.model.JBeneficiary;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class BeneficiaryMapper {
    private final AccountMapper accountMapper;
    private final CustomerMapper customerMapper;

    public List<Beneficiary> toModel(List<JBeneficiary> jBeneficiaries){
        return jBeneficiaries.stream().map(this::toModel).toList();
    }

    public Beneficiary toModel(JBeneficiary jBeneficiary){
        return Beneficiary.builder()
                .id(jBeneficiary.getId())
                .firstName(jBeneficiary.getFirstName())
                .lastName(jBeneficiary.getLastName())
                .beneficiaryAccount(accountMapper.toModel(jBeneficiary.getBeneficiaryAccount()))
                .owner(customerMapper.toModel(jBeneficiary.getOwner()))
                .build();
    }

    public List<JBeneficiary> toEntity(List<Beneficiary> beneficiaries){
        return beneficiaries.stream().map(this::toEntity).toList();
    }

    public JBeneficiary toEntity(Beneficiary beneficiary){
        return JBeneficiary.builder()
                .id(beneficiary.id())
                .firstName(beneficiary.firstName())
                .lastName(beneficiary.lastName())
                .beneficiaryAccount(accountMapper.toEntity(beneficiary.beneficiaryAccount()))
                .owner(customerMapper.toEntity(beneficiary.owner()))
                .build();
    }
}
