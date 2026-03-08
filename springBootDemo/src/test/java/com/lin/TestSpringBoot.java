package com.lin;

import com.lin.entity.Grade;
import com.lin.entity.Student;
import com.lin.mapper.StudentMapper;
import com.lin.mapper.StudentMapper;
import com.lin.mapper.gradeMapper;
import com.lin.service.GradeServiceImpl;
import com.lin.service.studentService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import com.lin.service.gradeService;

import java.util.Date;

@RunWith(SpringRunner.class)
@SpringBootTest
public class TestSpringBoot {

    @Autowired
    studentService studentservice;
    @Autowired
    gradeService gradeservice;
    @Autowired
    StudentMapper studentmapper;
    @Autowired
    gradeMapper grademapper;
    @Test
    public void test(){
        System.out.println(studentmapper.selectAll());
    }
    @Test
    public void test2(){
        System.out.println(grademapper.selectAll());
    }

    @Test
    public void test3(){
        Student student=new Student();
        student.setStudentId(54);
        student.setStudentName("蓝染");
        student.setSex("男");
        student.setStudentClass(4);
        studentservice.insertStudent(student);
    }
    @Test
    public void test4(){
        Grade grade=new Grade();
        grade.setGradeId(55);
        grade.setStudentId(11);
        grade.setSubject("物理");
        grade.setExamTime(new Date());
        grade.setScore(79);
        gradeservice.insertGrade(grade);
    }
    @Test
    public void test7(){
        Student student=studentservice.selectStudentById(11);
        System.out.println(student);
    }
    @Test
    public void test8(){
        Grade grade=gradeservice.selectGradeById(2);
        System.out.println(grade);
    }
    @Test
    public void test9(){
        Student student=new Student();
        student.setStudentId(54);
        student.setStudentName("赵千");
        student.setSex("女");
        student.setStudentClass(2);
        studentservice.updateStudent(student);
    }
    @Test
    public void test10(){
        Grade grade=new Grade();
        grade.setGradeId(55);
        grade.setStudentId(11);
        grade.setSubject("物理");
        grade.setExamTime(new Date());
        grade.setScore(95);
        gradeservice.updateGrade(grade);
    }
    @Test
    public void test5(){
        studentservice.deleteStudentById(54);
    }
    @Test
    public void test6(){
        gradeservice.deleteGradeById(55);
    }
}
