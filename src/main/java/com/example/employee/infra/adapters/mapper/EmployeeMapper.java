package com.example.employee.infra.adapters.mapper;

import com.example.employee.domain.model.Employee;
import com.example.employee.domain.model.Exam;
import com.example.employee.infra.adapters.out.entity.EmployeeJpaEntity;
import com.example.employee.infra.adapters.out.entity.ExamJpaEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmployeeMapper {

    public EmployeeJpaEntity mapToEntity(Employee employee){
        EmployeeJpaEntity employeeJpaEntity = new EmployeeJpaEntity();
        employeeJpaEntity.setName(employee.getName());
        employeeJpaEntity.setExams(mapExamsToEntity(employee,employeeJpaEntity));
        return employeeJpaEntity;
    }

    public Employee mapToModel(EmployeeJpaEntity employeeJpaEntity){
        Employee employee = new Employee();
        employee.setId(employeeJpaEntity.getId());
        employee.setName(employeeJpaEntity.getName());
        employee.setExams(mapExamsToModel(employeeJpaEntity));
        return employee;
    }


    private List<ExamJpaEntity> mapExamsToEntity(Employee employee,EmployeeJpaEntity employeeJpaEntity){
        List<Exam> exams= employee.getExams();
       return exams.stream().map(exam->{
            ExamJpaEntity examJpaEntity = new ExamJpaEntity();
            examJpaEntity.setExamName(exam.getExamName());
            examJpaEntity.setMark(exam.getMark());
            examJpaEntity.setEmployee(employeeJpaEntity);
            return examJpaEntity;
        }).collect(Collectors.toList());
    }

    private List<Exam> mapExamsToModel(EmployeeJpaEntity employeeJpaEntity){
        List<ExamJpaEntity> examJpaEntities = employeeJpaEntity.getExams();
        return examJpaEntities.stream().map(e->{
            Exam exam = new Exam();
            exam.setId(e.getId());
            exam.setExamName(e.getExamName());
            exam.setMark(e.getMark());
            return exam;
        }).collect(Collectors.toList());
    }

}
