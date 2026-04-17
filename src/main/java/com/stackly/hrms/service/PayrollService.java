package com.stackly.hrms.service;

import com.stackly.hrms.entity.Payroll;

import java.util.List;

public interface PayrollService {

    Payroll calculate(Long empId);

    List<Payroll> getAll();

    Payroll update(Long id, Payroll payroll);

    void delete(Long id);
}