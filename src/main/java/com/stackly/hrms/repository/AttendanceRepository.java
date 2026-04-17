package com.stackly.hrms.repository;

import com.stackly.hrms.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.employee.id=:id AND a.present=true")
    long countPresentDays(Long id);
}
