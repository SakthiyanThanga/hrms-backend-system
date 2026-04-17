package com.stackly.hrms.controller;

import com.stackly.hrms.entity.Attendance;
import com.stackly.hrms.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService service;

    @PostMapping
    public Attendance create(@RequestBody Attendance attendance) {
        return service.create(attendance);
    }

    @GetMapping
    public List<Attendance> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Attendance update(@PathVariable Long id, @RequestBody Attendance attendance) {
        return service.update(id, attendance);   // add this in service
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Attendance deleted";
    }
}