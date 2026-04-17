package com.stackly.hrms.serviceimpl;

import com.stackly.hrms.entity.Employee;
import com.stackly.hrms.entity.LeaveEntity;
import com.stackly.hrms.repository.EmployeeRepository;
import com.stackly.hrms.repository.LeaveRepository;
import com.stackly.hrms.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepo;
    private final EmployeeRepository employeeRepo;

    @Override
    public LeaveEntity apply(LeaveEntity leave) {

        Long empId = leave.getEmployee().getId();

        Employee emp = employeeRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        leave.setEmployee(emp);
        leave.setStatus("PENDING");

        return leaveRepo.save(leave);
    }

    @Override
    public List<LeaveEntity> getAll() {
        return leaveRepo.findAll();
    }

    @Override
    public LeaveEntity update(Long id, LeaveEntity leave) {

        LeaveEntity existing = leaveRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        Long empId = leave.getEmployee().getId();

        Employee emp = employeeRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existing.setStartDate(leave.getStartDate());
        existing.setEndDate(leave.getEndDate());
        existing.setStatus(leave.getStatus());
        existing.setEmployee(emp);

        return leaveRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        leaveRepo.deleteById(id);
    }

    @Override
    public LeaveEntity approve(Long id) {

        LeaveEntity leave = leaveRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("APPROVED");

        return leaveRepo.save(leave);
    }
}