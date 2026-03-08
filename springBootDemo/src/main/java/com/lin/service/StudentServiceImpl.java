package com.lin.service;

import com.lin.entity.Student;
import com.lin.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements studentService{
    @Autowired
    StudentMapper studentMapper;
    @Override
    public List<Student> listStudent() {
        return studentMapper.listStudent();
    }
    @Override
    public Student selectStudentById(Integer studentId) {
        return studentMapper.selectStudentById(studentId);
    }
    @Override
    public int insertStudent(Student student) {
        return studentMapper.insertStudent(student);
    }
    @Override
    public int deleteStudentById(Integer studentId) {
        return studentMapper.deleteStudentById(studentId);
    }
    @Override
    public int updateStudent(Student student) {
        return studentMapper.updateStudent(student);
    }
    @Override
    public Student findById() {
        return studentMapper.findById();
    }
}