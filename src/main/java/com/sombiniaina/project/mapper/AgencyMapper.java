package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Agency;
import com.sombiniaina.project.repository.model.JAgency;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AgencyMapper {
    public List<Agency> toModel(List<JAgency> jAgencies) {
        return jAgencies.stream().map(this::toModel).toList();
    }

    public Agency toModel(JAgency jAgency) {
        return Agency.builder()
                .id(jAgency.getId())
                .code(jAgency.getCode())
                .name(jAgency.getName())
                .address(jAgency.getAddress())
                .phone(jAgency.getPhone())
                .email(jAgency.getEmail())
                .active(jAgency.isActive())
                .build();
    }

    public List<JAgency> toEntity(List<Agency> agencies) {
        return agencies.stream().map(this::toEntity).toList();
    }

    public JAgency toEntity(Agency agency) {
        return JAgency.builder()
                .id(agency.id())
                .code(agency.code())
                .name(agency.name())
                .address(agency.address())
                .phone(agency.phone())
                .email(agency.email())
                .active(agency.active())
                .build();
    }
}
