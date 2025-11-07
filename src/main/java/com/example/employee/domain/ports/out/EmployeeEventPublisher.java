package com.example.employee.domain.ports.out;

import com.example.employee.domain.model.Employee;

public interface EmployeeEventPublisher {

    void publishEmployeeCreated(Employee employee);
}
