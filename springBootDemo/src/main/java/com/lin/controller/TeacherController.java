package com.lin.controller;

import com.lin.entity.Teacher;
import com.lin.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
@CrossOrigin(origins="*")
public class TeacherController {
    @Autowired
    TeacherService teacherService;
    @GetMapping(value="/teacherInfo",produces = {"application/json;charset=UTF-8"})
    public List<Teacher> listTeacher()
    {
        return teacherService.selectAll();
    }

    //    @DeleteMapping(value="/remove/{teacherId}", produces = {"application/json;charset=UTF-8"})
    @PostMapping(value="/remove/{teacherId}")
    public void delete(@PathVariable(value="teacherId")Integer teacherId)
    {
        teacherService.delete(teacherId);
    }

    @PostMapping(value="/add", produces = {"application/json;charset=UTF-8"})
    public void addTeacher(@RequestBody Teacher teacher)
    {
        teacherService.insert(teacher);
    }
    @PostMapping(value="/edit", produces = {"application/json;charset=UTF-8"})
    public void editTeacher(@RequestBody Teacher teacher)
    {
        teacherService.update(teacher);
    }


  /*@GetMapping(value="/teacherInfo/{teacherId}",produces = {"application/json;charset=UTF-8"})
    public Teacher teacherInfoById(@PathVariable(value="teacherId") Integer teacherId)
    {
        return teacherService.selectbyId(teacherId);
    }*/
}
