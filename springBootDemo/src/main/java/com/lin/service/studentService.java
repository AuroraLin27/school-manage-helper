package com.lin.service;

import com.lin.entity.Student;

import java.util.List;

public interface studentService{
    List<Student> listStudent();
    Student selectStudentById(Integer studentId);

    int insertStudent(Student student);

    int deleteStudentById(Integer studentId);

    int updateStudent(Student student);
    Student findById();
}