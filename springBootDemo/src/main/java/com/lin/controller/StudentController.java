package com.lin.controller;

import com.lin.entity.Student;
import com.lin.service.studentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "*")

public class StudentController {
    @Autowired
    studentService studentService;
    @GetMapping(value = "/student-info",produces = {"application/json;charset=UTF-8"})
    public List<Student> listStudentInfo(){
        Student student= studentService.findById();
        return studentService.listStudent();

    }
    @GetMapping(value = "/student-info/{studentId}",produces = {"application/json;charset=UTF-8"})
    public Student studentInfoById(@PathVariable(value = "studentId")Integer studentId){
        return studentService.selectStudentById(studentId);
    }

    @PostMapping(value = "/student-add",produces = {"application/json;charset=UTF-8"})
    public void addStudent(@RequestBody Student student){
        studentService.insertStudent(student);
    }

    @PostMapping(value = "/student-remove/{studentId}",produces = {"application/json;charset=UTF-8"})
    public void removeStudent(@PathVariable("studentId") Integer studentId){
        studentService.deleteStudentById(studentId);
    }
    @PostMapping(value = "/student-edit",produces = {"application/json;charset=UTF-8"})
    public void editStudent(@RequestBody Student student){
        studentService.updateStudent(student);
    }
}
