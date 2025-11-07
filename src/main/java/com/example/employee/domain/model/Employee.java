package com.example.employee.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {

    private Long id;
    private String name;
    private List<Exam> exams = new ArrayList<>();

}
