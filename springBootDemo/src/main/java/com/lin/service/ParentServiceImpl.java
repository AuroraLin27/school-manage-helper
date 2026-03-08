package com.lin.service;

import com.lin.entity.Parent;
import com.lin.entity.Student;
import com.lin.mapper.ParentMapper;
import com.lin.mapper.StudentMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Mapper
@Service
public class ParentServiceImpl implements ParentService {
    @Autowired
    ParentMapper parentMapper;

    @Override
    public List<Parent> listParent() {
        return parentMapper.listParent();
    }

    @Override
    public int insert(Parent parent) {
        return parentMapper.insert(parent);
    }

    @Override
    public int delete(Integer parentId) {
        return parentMapper.delete(parentId);
    }

    @Override
    public int update(Parent parent) {
        return parentMapper.update(parent);
    }


}
