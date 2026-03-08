package com.lin;


import com.lin.entity.Homework;
import com.lin.mapper.HomeworkMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;
import java.util.List;


@RunWith(SpringRunner.class)
@SpringBootTest
public class TestHomework
{
    @Autowired
    HomeworkMapper homeworkMapper;
    @Test
    public void test1()
    {
        List<Homework> homework=homeworkMapper.listHomework();
        for (Homework h:homework)
        {
            System.out.println(h);
        }
    }

    @Test
    public void test2(){
        Homework homework =new Homework();
        homework.setHomeworkId(110);
        homework.setCommitTime(new Date());
        homework.setSubject("数学");
        homework.setCompletionStatus("良好");
        homework.setStudentId(6);
        homeworkMapper.insertHomework(homework);
    }
    @Test
    public void test3(){
        Homework homework=new Homework();
        homework.setHomeworkId(100);
        homework.setSubject("语文");
        homework.setStudentId(7);
        homework.setCommitTime(new Date());
        homework.setCompletionStatus("优秀");
        homeworkMapper.updateHomework(homework);
    }
    @Test
    public void test4(){
        homeworkMapper.deleteHomeworkById(110);
    }

}