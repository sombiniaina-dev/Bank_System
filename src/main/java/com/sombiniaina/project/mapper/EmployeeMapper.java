package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Employee;
import com.sombiniaina.project.repository.model.JEmployee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class EmployeeMapper {
    private final AgencyMapper agencyMapper;
    private final AppUserMapper appUserMapper;

    public List<Employee> toModel(List<JEmployee> jEmployees) {
        return jEmployees.stream().map(this::toModel).toList();
    }

    public Employee toModel(JEmployee jEmployee) {
        return Employee.builder()
                .id(jEmployee.getId())
                .user(appUserMapper.toModel(jEmployee.getUser()))
                .firstName(jEmployee.getFirstName())
                .lastName(jEmployee.getLastName())
                .agency(agencyMapper.toModel(jEmployee.getAgency()))
                .build();
    }

    public List<JEmployee> toEntity(List<Employee> employees) {
        return employees.stream().map(this::toEntity).toList();
    }

    public JEmployee toEntity(Employee employee) {
        return JEmployee.builder()
                .id(employee.id())
                .user(appUserMapper.toEntity(employee.user()))
                .firstName(employee.firstName())
                .lastName(employee.lastName())
                .agency(agencyMapper.toEntity(employee.agency()))
                .build();
    }
}
