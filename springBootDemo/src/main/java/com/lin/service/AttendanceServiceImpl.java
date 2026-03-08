package com.lin.service;
import com.lin.entity.Attendance;
import com.lin.mapper.AttendanceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService{
    @Autowired
    AttendanceMapper attendanceMapper;

    @Override
    public List<Attendance> listAttendance() {
        return attendanceMapper.listAttendance();
    }

    @Transactional
    @Override
    public void insertAttendance(Attendance attendance) {
        // 插入 attendance 表
      attendanceMapper.insertAttendanceMain(attendance);
        //attendance.setAttendanceId(i);
       /* System.out.println(i.getAttendanceId());
        // 插入 attend 表
        attendanceMapper.insertAttendanceDetail(i);*/
    }

    @Transactional
    @Override
    public void deleteAttendanceById(int attendanceId) {
        // 在事务中执行两个删除操作
       // attendanceMapper.deleteAttendanceFromDetailTable(attendanceId);
        attendanceMapper.deleteAttendanceFromMainTable(attendanceId);

    }

    @Transactional
    @Override
    public void updateAttendance(Attendance attendance) {
        // 更新 attendance 表
        attendanceMapper.updateAttendanceMain(attendance);
        // 更新 attend 表
       /* attendanceMapper.updateAttendanceDetail(attendance);*/
    }
}
