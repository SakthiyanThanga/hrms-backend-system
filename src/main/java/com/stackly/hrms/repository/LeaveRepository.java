package com.stackly.hrms.repository;

import com.stackly.hrms.entity.LeaveEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRepository extends JpaRepository<LeaveEntity, Long> {
}
