package com.lin.controller;

import com.lin.entity.User;
import com.lin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/selectAll")
    public List<User> selectAll(){
        return  userService.selectAll();
    }

    @DeleteMapping("/delete")
    public void delete(int id) {
        userService.delete(id);
    }

    @PostMapping("/insert")
    public void insert(User user) {
        userService.insert(user);
    }

    @PostMapping("/update")
    public void update(User user) {
        userService.update(user);
    }
}
