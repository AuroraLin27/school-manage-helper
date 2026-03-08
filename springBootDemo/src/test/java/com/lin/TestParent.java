package com.lin;

import com.lin.entity.Attendance;
import com.lin.entity.Parent;
import com.lin.mapper.ParentMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class TestParent {
    @Autowired
    ParentMapper parentMapper;

    @Test
    public void test1(){
        List<Parent> parents=parentMapper.listParent();
        for (Parent a: parents)
        {
            System.out.println(a);
        }
    }

    @Test
    public void test2(){
        Parent parent=new Parent();
        parent.setParentId(99);
        parent.setStudentId(7);
        parent.setParentName("大强");
        parent.setAddress("北京");
        parent.setPhone("111");
        parentMapper.insert(parent);
    }

    @Test
    public void test3(){
        Parent parent=new Parent();
        parent.setParentId(99);
        parent.setStudentId(7);
        parent.setParentName("小强");
        parent.setAddress("天津");
        parent.setPhone("221");
        parentMapper.update(parent);
    }

    @Test
    public void test4(){
        parentMapper.delete(99);
    }
}
