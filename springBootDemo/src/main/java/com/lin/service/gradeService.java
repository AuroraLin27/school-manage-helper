package com.lin.service;

import com.lin.entity.Grade;
import com.lin.entity.Student;

import java.util.List;

public interface gradeService{

    List<Grade> listGrade();
    Grade selectGradeById(Integer gradeId);
    int insertGrade(Grade grade);
    int deleteGradeById(Integer gradeId);
    int updateGrade(Grade grade);
    Grade findById();
}