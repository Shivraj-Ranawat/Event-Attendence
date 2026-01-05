package com.attendance.repository;

import com.attendance.entity.EventAttendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventAttendanceRepository   extends JpaRepository<EventAttendance, Long {
    boolean existsByEventIdAndStudentId(Long eventId, Long id);

}
