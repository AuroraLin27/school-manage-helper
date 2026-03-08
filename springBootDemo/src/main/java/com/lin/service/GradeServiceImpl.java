package com.lin.service;

import com.lin.entity.Grade;
import com.lin.mapper.gradeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeServiceImpl implements gradeService{
    @Autowired
    gradeMapper gradeMapper;
    @Override
    public List<Grade> listGrade() {
        return gradeMapper.listGrade();
    }
    @Override
    public Grade selectGradeById(Integer gradeId) {
        return gradeMapper.selectGradeById(gradeId);
    }
    @Override
    public int insertGrade(Grade grade) {
        return gradeMapper.insertGrade(grade);
    }
    @Override
    public int deleteGradeById(Integer gradeId) {
        return gradeMapper.deleteGradeById(gradeId);
    }
    @Override
    public int updateGrade(Grade grade) {
        return gradeMapper.updateGrade(grade);
    }
    @Override
    public Grade findById() {
        return gradeMapper.findById();
    }
}