package com.example.employee.config;

import com.example.employee.domain.model.Employee;
import com.example.employee.domain.model.Exam;
import com.example.employee.domain.service.EmployeeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

//@Component
public class EmployeeSeeder implements CommandLineRunner {

    private EmployeeService employeeService;

    public EmployeeSeeder(EmployeeService employeeService){
        this.employeeService= employeeService;
    }

    @Override
    public void run(String... args) throws Exception {
//        Employee employee= new Employee();
//        Exam exam= new Exam();
//        exam.setExamName("Java");
//        exam.setMark(90);
//        employee.setName("Ghani");
//        employee.setExams(Arrays.asList(exam));
//
//        employeeService.saveEmployee(employee);
    }
}
