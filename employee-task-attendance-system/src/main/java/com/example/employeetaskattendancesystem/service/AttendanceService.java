package com.example.employeetaskattendancesystem.service;

import com.example.employeetaskattendancesystem.entity.Attendance;

import java.util.List;

public interface AttendanceService {

    Attendance markAttendance(Attendance attendance);

    List<Attendance> getAllAttendance();

    Attendance getAttendanceById(Long id);

    List<Attendance> getAttendanceByEmployee(Long employeeId);

    Attendance updateAttendance(Long id, Attendance attendance);

    void deleteAttendance(Long id);
}
