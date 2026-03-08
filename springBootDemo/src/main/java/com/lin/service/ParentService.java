package com.lin.service;

import com.lin.entity.Parent;
import com.lin.entity.Student;

import java.util.List;

public interface ParentService{
    List<Parent> listParent();

    int insert(Parent parent);

    int delete(Integer parentId);

    int update(Parent parent);
}
