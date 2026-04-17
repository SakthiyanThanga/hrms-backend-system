package com.stackly.hrms.serviceimpl;

import com.stackly.hrms.entity.Employee;
import com.stackly.hrms.entity.Payroll;
import com.stackly.hrms.repository.AttendanceRepository;
import com.stackly.hrms.repository.EmployeeRepository;
import com.stackly.hrms.repository.PayrollRepository;
import com.stackly.hrms.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PayrollServiceImpl implements PayrollService {

    private final AttendanceRepository attendanceRepo;
    private final PayrollRepository payrollRepo;
    private final EmployeeRepository employeeRepo;

    @Override
    public Payroll calculate(Long empId) {

        Employee emp = employeeRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        long days = attendanceRepo.countPresentDays(empId);
        double perDay = emp.getSalary() / 30;
        double net = days * perDay;

        Payroll payroll = new Payroll();
        payroll.setNetSalary(net);
        payroll.setEmployee(emp);

        return payrollRepo.save(payroll);
    }

    @Override
    public List<Payroll> getAll() {
        return payrollRepo.findAll();
    }

    @Override
    public Payroll update(Long id, Payroll payroll) {

        Payroll existing = payrollRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));

        Long empId = payroll.getEmployee().getId();

        Employee emp = employeeRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existing.setNetSalary(payroll.getNetSalary());
        existing.setEmployee(emp);

        return payrollRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        payrollRepo.deleteById(id);
    }
}