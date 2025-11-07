package com.example.employee.domain.service;

import com.example.employee.domain.model.Employee;
import com.example.employee.domain.ports.in.EmployeeUseCase;
import com.example.employee.exception.EmployeeNotFoundException;
import com.example.employee.infra.adapters.mapper.EmployeeMapper;
import com.example.employee.infra.adapters.out.EmployeeRepositoryImpl;
import com.example.employee.infra.adapters.out.entity.EmployeeJpaEntity;
import com.example.employee.infra.adapters.out.messaging.KafkaEmployeeEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService implements EmployeeUseCase {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private KafkaEmployeeEventPublisher kafkaEmployeeEventPublisher;
    private EmployeeRepositoryImpl employeeRepository;
    private EmployeeMapper employeeMapper;
    public EmployeeService(KafkaEmployeeEventPublisher kafkaEmployeeEventPublisher,EmployeeRepositoryImpl employeeRepository,EmployeeMapper employeeMapper){
        this.kafkaEmployeeEventPublisher = kafkaEmployeeEventPublisher;
        this.employeeRepository= employeeRepository;
        this.employeeMapper = employeeMapper;
    }


    @Override
    public void publishEmployee(Employee employee) {
        this.kafkaEmployeeEventPublisher.publishEmployeeCreated(employee);
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        try{
            EmployeeJpaEntity employeeJpaEntity = employeeMapper.mapToEntity(employee);
            logger.info("Attempting to save employee: {}", employeeJpaEntity.getName());
            EmployeeJpaEntity savedEmployeeJpaEntity = employeeRepository.saveEmployee(employeeJpaEntity);
            logger.info("Successfully saved the employee: {}", employeeJpaEntity.getName());
            return employeeMapper.mapToModel(savedEmployeeJpaEntity);
        }catch(Exception ex){
            logger.info("Error Saving the employee"+ ex);
            return null;
        }

    }

    @Override
    public Employee findByEmployeeName(String name) {
       return employeeRepository.findByEmployeeName(name)
               .map(employeeMapper::mapToModel)
               .orElseThrow(()->new EmployeeNotFoundException("No Employee found for name: " + name));
    }

    @Override
    public List<Employee> findByExamName(String name) {
        return employeeRepository.findByExamName(name)
                .stream()
                .map(employeeMapper::mapToModel)
                .collect(Collectors.toList());
    }
}
