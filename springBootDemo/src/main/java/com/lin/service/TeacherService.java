package com.lin.service;

import com.lin.entity.Teacher;
import org.springframework.stereotype.Service;

import java.util.List;


public interface TeacherService {
    List<Teacher> selectAll();
    //   Teacher selectById(int teacherId);
    int delete(int teacherId);
    int update(Teacher teacher);
    int  insert(Teacher teacher);
}
