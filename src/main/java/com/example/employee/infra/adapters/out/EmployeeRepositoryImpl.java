package com.example.employee.infra.adapters.out;

import com.example.employee.domain.model.Employee;
import com.example.employee.domain.ports.out.EmployeeRepository;
import com.example.employee.exception.EmployeeNotFoundException;
import com.example.employee.infra.adapters.mapper.EmployeeMapper;
import com.example.employee.infra.adapters.out.entity.EmployeeJpaEntity;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeRepositoryImpl.class);

    private EmployeeJpaRepository employeeJpaRepository;

    public EmployeeRepositoryImpl(EmployeeJpaRepository employeeJpaRepository){
        this.employeeJpaRepository = employeeJpaRepository;
    }

    @Override
    @Transactional
    public EmployeeJpaEntity saveEmployee(EmployeeJpaEntity employeeJpaEntity) {
     return employeeJpaRepository.save(employeeJpaEntity);
    }

    @Override
    public Optional<EmployeeJpaEntity> findByEmployeeName(String name) {
         return employeeJpaRepository.findByName(name);
    }

    @Override
    public List<EmployeeJpaEntity> findByExamName(String name) {
        return employeeJpaRepository.findByExamName(name);
    }


}
