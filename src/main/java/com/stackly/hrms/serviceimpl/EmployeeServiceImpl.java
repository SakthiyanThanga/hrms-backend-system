package com.stackly.hrms.serviceimpl;

import com.stackly.hrms.dto.EmployeeDto;
import com.stackly.hrms.entity.Department;
import com.stackly.hrms.entity.Employee;
import com.stackly.hrms.repository.DepartmentRepository;
import com.stackly.hrms.repository.EmployeeRepository;
import com.stackly.hrms.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;
    private final DepartmentRepository deptRepo;

    @Override
    public Employee create(EmployeeDto dto) {

        if (repo.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Duplicate employee");
        }

        Department dept = deptRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Employee emp = new Employee(null, dto.getName(), dto.getEmail(), dto.getSalary(), dept);
        return repo.save(emp);
    }

    @Override
    public List<Employee> getAll() {
        return repo.findAll();
    }

    @Override
    public Employee update(Long id, EmployeeDto dto) {

        Employee emp = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setSalary(dto.getSalary());

        return repo.save(emp);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}