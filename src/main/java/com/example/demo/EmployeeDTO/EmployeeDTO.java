package com.example.demo.EmployeeDTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class EmployeeDTO
{
    private String empName;

    private int age;

    private double sal;

    private long id;

    public EmployeeDTO(String empName, int age, double sal, long id) {
        this.empName = empName;
        this.age = age;
        this.sal = sal;
        this.id = id;
    }
}
