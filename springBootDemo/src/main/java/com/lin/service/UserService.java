package com.lin.service;

import com.lin.entity.User;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserService {
    List<User> selectAll();
    void delete(int id);
    void insert(User user);
    void update(User user);
}
