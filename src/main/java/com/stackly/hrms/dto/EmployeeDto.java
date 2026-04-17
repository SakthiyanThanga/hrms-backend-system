package com.stackly.hrms.dto;

import lombok.Data;

@Data
public class EmployeeDto {
    private String name;
    private String email;
    private Double salary;
    private Long departmentId;
}
