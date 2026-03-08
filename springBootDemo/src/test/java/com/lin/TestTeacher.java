package com.lin;

import com.lin.entity.Teacher;
import com.lin.mapper.TeacherMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class TestTeacher {

    @Autowired
    TeacherMapper teacherMapper;
    @Test
    public void test1(){
        List<Teacher> teachers=teacherMapper.selectAll();
        for (Teacher t:teachers)
        {
            System.out.println(t);
        }
    }
    @Test
    public void test2(){
        Teacher teacher =new Teacher();
        teacher.setTeacherId(100);
        teacher .setTeacherName("霍尔顿");
        teacher.setSubject("语文");
        teacher.setPhoneNumber("11111111111");
        teacher.setPosition("正高级");
        teacherMapper.insert(teacher);

    }
    @Test
    public void test3(){
        Teacher teacher =new Teacher();
        teacher.setTeacherName("霍尔顿");
        teacher.setTeacherId(100);
        teacher.setPhoneNumber("22222222222");
        teacher.setSubject("英语");
        teacher.setPosition("高级");
        teacherMapper.update(teacher);
    }
    @Test
    public void test4(){
        teacherMapper.delete(100);
    }


}