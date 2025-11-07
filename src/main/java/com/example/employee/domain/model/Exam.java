package com.example.employee.domain.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Exam{
    private Long id;
    private String examName;
    private Integer mark;
}
