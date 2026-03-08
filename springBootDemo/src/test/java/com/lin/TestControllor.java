package com.lin;

import com.lin.entity.Grade;
import com.lin.entity.User;
import com.lin.service.*;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;

@RunWith(SpringRunner.class)
@SpringBootTest
public class TestControllor{

    @Autowired
    UserService userService;

    @Autowired
    HomeworkService homeworkService;

    @Autowired
    gradeService gradeService;

    @Autowired
    AttendanceService attendanceService;
    //删除
    @Test
    public void test1(){
        //userService.delete(2);
        System.out.println(attendanceService.listAttendance());
    }

    //插入
    @Test
    public void test2(){
        User user=new User(2,"小四","1568","女",new Date(),new Date());

        userService.insert(user);
        System.out.println(userService.selectAll());
    }

    //更改


    @Test
    public void test3(){
        homeworkService.deleteHomeworkById(5);
    }

}
