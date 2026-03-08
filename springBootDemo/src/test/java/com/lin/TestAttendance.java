package com.lin;

import com.lin.entity.Attendance;
import com.lin.entity.Homework;
import com.lin.mapper.AttendanceMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class TestAttendance {
    @Autowired
    AttendanceMapper attendanceMapper;

    @Test
    public void test1() {
        List<Attendance> attendance=attendanceMapper.listAttendance();
        for (Attendance a: attendance)
        {
            System.out.println(a);
        }
    }
    @Test
    public void test2() {
        Attendance attendance=new Attendance();
        attendance.setAttendanceId(75);
        attendance.setDate(new Date());
        attendance.setStatus("旷课");
        attendance.setStudentId(7);

        attendanceMapper.insertAttendanceMain(attendance);
    }
    @Test
    public void test3()
    {
        Attendance attendance=new Attendance();
        attendance.setAttendanceId(75);
        attendance.setDate(new Date());
        attendance.setStatus("请假");
        attendance.setStudentId(8);
        attendanceMapper.updateAttendanceMain(attendance);
    }
    @Test
    public void test4()
    {

        attendanceMapper.deleteAttendanceFromMainTable(75);
    }
}