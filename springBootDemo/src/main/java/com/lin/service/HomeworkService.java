package com.lin.service;

import com.lin.entity.Homework;

import java.util.List;

public interface HomeworkService {
    List<Homework> listHomework();

    //  Homework selectHomeworkById(Integer homeworkId,Integer studentId);
    void insertHomework(Homework homework);
    void deleteHomeworkById(Integer homeworkId);
    void updateHomework(Homework homework) ;
}
