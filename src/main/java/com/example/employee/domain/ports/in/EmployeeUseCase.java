package com.example.employee.domain.ports.in;

import com.example.employee.domain.model.Employee;

import java.util.List;

public interface EmployeeUseCase {

    void publishEmployee(Employee employee);
    Employee saveEmployee(Employee employee);

    Employee findByEmployeeName(String name);

    List<Employee> findByExamName(String name);

}
