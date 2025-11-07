package com.example.employee.domain.ports.out;

import com.example.employee.domain.model.Employee;
import com.example.employee.infra.adapters.out.entity.EmployeeJpaEntity;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

    EmployeeJpaEntity saveEmployee(EmployeeJpaEntity employeeJpaEntity);

    Optional<EmployeeJpaEntity> findByEmployeeName(String name);

    List<EmployeeJpaEntity> findByExamName(String name);
}
