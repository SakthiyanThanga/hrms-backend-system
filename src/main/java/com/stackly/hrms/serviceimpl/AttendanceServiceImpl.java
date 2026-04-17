package com.stackly.hrms.serviceimpl;

import com.stackly.hrms.entity.Attendance;
import com.stackly.hrms.entity.Employee;
import com.stackly.hrms.repository.AttendanceRepository;
import com.stackly.hrms.repository.EmployeeRepository;
import com.stackly.hrms.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final EmployeeRepository employeeRepo;

    @Override
    public Attendance create(Attendance attendance) {

        Long empId = attendance.getEmployee().getId();

        // ✅ FETCH FULL EMPLOYEE
        Employee emp = employeeRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        attendance.setEmployee(emp);   // ✅ IMPORTANT

        return attendanceRepo.save(attendance);
    }

    @Override
    public List<Attendance> getAll() {
        return attendanceRepo.findAll();
    }
    @Override
    public Attendance update(Long id, Attendance att) {

        Attendance existing = attendanceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        Long empId = att.getEmployee().getId();

        Employee emp = employeeRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existing.setDate(att.getDate());
        existing.setPresent(att.isPresent());
        existing.setEmployee(emp);

        return attendanceRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        attendanceRepo.deleteById(id);
    }
}
