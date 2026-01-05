package com.attendance.service;

import com.attendance.entity.Attendance;
import com.attendance.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {
    @Autowired
    private AttendanceRepository attendanceRepository;

    // Faculty marks attendance
    public void markAttendance(String studentId, String subject, String slot, boolean present) {

        Attendance att = attendanceRepository
                .findByStudentId(studentId)
                .stream()
                .filter(a -> a.getSubjectName().equals(subject) && a.getSlot().equals(slot))
                .findFirst()
                .orElse(null);

        if (att == null) {
            att = new Attendance();
            att.setStudentId(studentId);
            att.setSubjectName(subject);
            att.setSlot(slot);
            att.setTotalClasses(0);
            att.setAttendedClasses(0);
        }

        att.setTotalClasses(att.getTotalClasses() + 1);

        if (present) {
            att.setAttendedClasses(att.getAttendedClasses() + 1);
        }

        attendanceRepository.save(att);
    }

    // Student views attendance
    public List<Attendance> getAttendanceByStudent(String studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }
}
