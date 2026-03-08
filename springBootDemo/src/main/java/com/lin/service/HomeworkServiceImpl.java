package com.lin.service;

import com.lin.entity.Homework;
import com.lin.mapper.HomeworkMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeworkServiceImpl implements HomeworkService{

    private final HomeworkMapper homeworkMapper;

    @Autowired
    public HomeworkServiceImpl(HomeworkMapper homeworkMapper1) {
        this.homeworkMapper = homeworkMapper1;
    }
    @Override
    public List<Homework> listHomework() {
        return homeworkMapper.listHomework();
    }


    @Override
    public void insertHomework(Homework homework) {
        homeworkMapper.insertHomework(homework);
    }

    @Override
    public void deleteHomeworkById(Integer homeworkId) {
        homeworkMapper.deleteHomeworkById(homeworkId);
    }

    @Override
    public void updateHomework(Homework homework) {
        homeworkMapper.updateHomework(homework);
    }
}
