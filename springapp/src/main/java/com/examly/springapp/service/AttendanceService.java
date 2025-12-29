package com.examly.springapp.service;

import com.examly.springapp.model.Attendance;
import java.util.List;
import java.util.Optional;

public interface AttendanceService {
    Attendance createAttendance(Attendance attendance);
    Attendance updateAttendance(Long id, Attendance attendance);
    List<Attendance> getAllAttendances();
    Optional<Attendance> getAttendanceById(Long id);
    List<Attendance> getAttendancesByMemberId(Long memberId);
    List<Attendance> getAttendancesByStatus(String status);
    void deleteAttendance(Long id);
}
