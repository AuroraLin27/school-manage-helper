package com.lin.service;

import com.lin.entity.Teacher;
import com.lin.mapper.TeacherMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService{
    @Autowired
    TeacherMapper teacherMapper;
    @Override
    public List<Teacher> selectAll() {
        return teacherMapper.selectAll();
    }
    @Override
    public int delete(int teacherId) {
        return teacherMapper.delete(teacherId);
    }

    @Override
    public int update(Teacher teacher) {
        return teacherMapper.update(teacher);
    }

    @Override
    public int  insert(Teacher teacher) {
        return teacherMapper.insert(teacher);
    }

/*  @Override
    public Teacher selectById(int teacherId) {
       return teacherMapper.selectById(teacherId);
    }
*/}
