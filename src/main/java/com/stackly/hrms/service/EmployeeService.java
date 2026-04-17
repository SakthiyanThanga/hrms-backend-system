package com.stackly.hrms.service;

import com.stackly.hrms.dto.EmployeeDto;
import com.stackly.hrms.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee create(EmployeeDto dto);
    List<Employee> getAll();

    Employee update(Long id, EmployeeDto dto);
    void delete(Long id);
}
