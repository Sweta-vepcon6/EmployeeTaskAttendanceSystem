package com.example.employeetaskattendancesystem.service.impl;

import com.example.employeetaskattendancesystem.entity.Attendance;
import com.example.employeetaskattendancesystem.entity.Employee;
import com.example.employeetaskattendancesystem.repository.AttendanceRepository;
import com.example.employeetaskattendancesystem.repository.EmployeeRepository;
import com.example.employeetaskattendancesystem.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Attendance markAttendance(Attendance attendance) {

        Employee employee = employeeRepository.findById(attendance.getEmployee().getId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        attendanceRepository.findByEmployeeAndAttendanceDate(employee, attendance.getAttendanceDate())
                .ifPresent(a -> {
                    throw new RuntimeException("Attendance already marked for this date");
                });

        attendance.setEmployee(employee);

        return attendanceRepository.save(attendance);
    }

    @Override
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    @Override
    public Attendance getAttendanceById(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));
    }

    @Override
    public List<Attendance> getAttendanceByEmployee(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return attendanceRepository.findByEmployee(employee);
    }

    @Override
    public Attendance updateAttendance(Long id, Attendance attendance) {

        Attendance existingAttendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        existingAttendance.setAttendanceDate(attendance.getAttendanceDate());
        existingAttendance.setStatus(attendance.getStatus());
        existingAttendance.setCheckInTime(attendance.getCheckInTime());
        existingAttendance.setCheckOutTime(attendance.getCheckOutTime());

        return attendanceRepository.save(existingAttendance);
    }

    @Override
    public void deleteAttendance(Long id) {

        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        attendanceRepository.delete(attendance);
    }
}