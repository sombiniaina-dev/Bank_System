package com.sombiniaina.project.mapper;

import com.sombiniaina.project.model.Employee;
import com.sombiniaina.project.repository.model.JEmployee;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

  private final AgencyMapper agencyMapper;
  private final AppUserMapper appUserMapper;

  public EmployeeMapper(AgencyMapper agencyMapper, AppUserMapper appUserMapper) {
    this.agencyMapper = agencyMapper;
    this.appUserMapper = appUserMapper;
  }

  public List<Employee> toModel(List<JEmployee> jEmployees) {
    return jEmployees.stream().map(this::toModel).toList();
  }

  public Employee toModel(JEmployee jEmployee) {
    return Employee.builder()
        .id(jEmployee.getId())
        .user(jEmployee.getUser() == null ? null : appUserMapper.toModel(jEmployee.getUser()))
        .firstName(jEmployee.getFirstName())
        .lastName(jEmployee.getLastName())
        .agency(jEmployee.getAgency() == null ? null : agencyMapper.toModel(jEmployee.getAgency()))
        .build();
  }

  public List<JEmployee> toEntity(List<Employee> employees) {
    return employees.stream().map(this::toEntity).toList();
  }

  public JEmployee toEntity(Employee employee) {
    return JEmployee.builder()
        .id(employee.id())
        .firstName(employee.firstName())
        .lastName(employee.lastName())
        .build();
  }
}
