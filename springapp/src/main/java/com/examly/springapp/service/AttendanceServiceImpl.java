package com.examly.springapp.service;

import com.examly.springapp.model.Attendance;
import com.examly.springapp.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceServiceImpl implements AttendanceService {
    
    @Autowired
    private AttendanceRepository attendanceRepository;
    
    @Override
    public Attendance createAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }
    
    @Override
    public Attendance updateAttendance(Long id, Attendance attendance) {
        attendance.setAttendanceId(id);
        return attendanceRepository.save(attendance);
    }
    
    @Override
    public List<Attendance> getAllAttendances() {
        return attendanceRepository.findAll();
    }
    
    @Override
    public Optional<Attendance> getAttendanceById(Long id) {
        return attendanceRepository.findById(id);
    }
    
    @Override
    public List<Attendance> getAttendancesByMemberId(Long memberId) {
        return attendanceRepository.findByMember_Id(memberId);
    }
    
    @Override
    public List<Attendance> getAttendancesByStatus(String status) {
        return attendanceRepository.findByStatus(status);
    }
    
    @Override
    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }
}