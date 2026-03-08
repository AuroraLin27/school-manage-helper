package com.lin.controller;

import com.lin.entity.Grade;
import com.lin.service.gradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grade")
@CrossOrigin(origins = "*")
public class GradeController {
    @Autowired
    gradeService gradeService;

    @GetMapping(value = "/grade-info",produces = {"application/json;charset=UTF-8"})
    public List<Grade> listGradeInfo(){
        Grade grade= gradeService.findById();
        return gradeService.listGrade();

    }

    @GetMapping(value = "/grade-info/{gradeId}",produces = {"application/json;charset=UTF-8"})
    public Grade gradeInfoById(@PathVariable(value = "gradeId")Integer gradeId){
        return gradeService.selectGradeById(gradeId);
    }

    @PostMapping(value = "/grade-add",produces = {"application/json;charset=UTF-8"})
    public void addGrade(@RequestBody Grade grade){
        gradeService.insertGrade(grade);
    }


    @PostMapping(value = "/grade-remove/{gradeId}",produces = {"application/json;charset=UTF-8"})
    public void removeGrade(@PathVariable("gradeId") Integer gradeId){
        gradeService.deleteGradeById(gradeId);
    }

    @PostMapping(value = "/grade-edit",produces = {"application/json;charset=UTF-8"})
    public void editGrade(@RequestBody Grade grade){
        gradeService.updateGrade(grade);
    }
}

