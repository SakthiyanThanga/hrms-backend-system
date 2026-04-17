package com.stackly.hrms.service;

import com.stackly.hrms.entity.Attendance;

import java.util.List;

public interface AttendanceService {

    Attendance create(Attendance attendance);

    List<Attendance> getAll();

    Attendance update(Long id, Attendance attendance);
    void delete(Long id);
}