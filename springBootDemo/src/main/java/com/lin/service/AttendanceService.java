package com.lin.service;
import com.lin.entity.Attendance;
import java.util.List;
public interface AttendanceService {
    List<Attendance> listAttendance();
    void insertAttendance(Attendance attendance);
    void deleteAttendanceById(int attendanceId);
    void updateAttendance(Attendance attendance);
}
