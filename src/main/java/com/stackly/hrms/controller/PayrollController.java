package com.stackly.hrms.controller;

import com.stackly.hrms.entity.Payroll;
import com.stackly.hrms.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payroll")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService service;

    @GetMapping("/{id}")
    public Payroll calculate(@PathVariable Long id) {
        return service.calculate(id);
    }

    @GetMapping
    public List<Payroll> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Payroll update(@PathVariable Long id, @RequestBody Payroll payroll) {
        return service.update(id, payroll);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Payroll deleted";
    }
}