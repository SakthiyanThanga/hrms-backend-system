package com.stackly.hrms.controller;

import com.stackly.hrms.entity.LeaveEntity;
import com.stackly.hrms.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveService service;

    @PostMapping
    public LeaveEntity apply(@RequestBody LeaveEntity leave) {
        return service.apply(leave);
    }

    @GetMapping
    public List<LeaveEntity> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public LeaveEntity update(@PathVariable Long id, @RequestBody LeaveEntity leave) {
        return service.update(id, leave);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Leave deleted";
    }

    @PutMapping("/approve/{id}")
    public LeaveEntity approve(@PathVariable Long id) {
        return service.approve(id);
    }
}