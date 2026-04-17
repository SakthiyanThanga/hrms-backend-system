package com.stackly.hrms.service;

import com.stackly.hrms.entity.LeaveEntity;

import java.util.List;

public interface LeaveService {

    LeaveEntity apply(LeaveEntity leave);

    List<LeaveEntity> getAll();

    LeaveEntity update(Long id, LeaveEntity leave);

    void delete(Long id);

    LeaveEntity approve(Long id);
}