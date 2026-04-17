package com.stackly.hrms.controller;

import com.stackly.hrms.dto.EmployeeDto;
import com.stackly.hrms.entity.Employee;
import com.stackly.hrms.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService service;

    @PostMapping
    public Employee create(@RequestBody EmployeeDto dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody EmployeeDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Employee deleted successfully";
    }

}
