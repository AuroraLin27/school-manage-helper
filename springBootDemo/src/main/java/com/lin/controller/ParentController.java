package com.lin.controller;

import com.lin.entity.Parent;
import com.lin.service.ParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/parent")

public class ParentController {
    @Autowired
    ParentService parentService;

    @GetMapping(value="/list", produces = {"application/json;charset=UTF-8"})
    public List<Parent> listParent(){
        return parentService.listParent();
    }

    @PostMapping(value = "/insert",produces = {"application/json;charset=UTF-8"})
    public void insertParent(@RequestBody Parent parent) {
        parentService.insert(parent);
    }

    @PostMapping(value = "/update",produces = {"application/json;charset=UTF-8"})
    public void updateParent(@RequestBody Parent parent) {
        parentService.update(parent);
    }

    @PostMapping(value = "/delete/{parentId}",produces = {"application/json;charset=UTF-8"})
    public void deleteParent(@PathVariable("parentId") Integer parentId) {
        parentService.delete(parentId);
    }

}

