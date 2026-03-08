package com.lin.controller;

import com.lin.entity.Homework;
import com.lin.service.HomeworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/homework")
@CrossOrigin(origins="*")
public class HomeworkController {
    private final HomeworkService homeworkService;

    @Autowired
    public HomeworkController(HomeworkService homeworkService) {
        this.homeworkService = homeworkService;
    }

    @GetMapping(value = "/listHomework",produces = {"application/json;charset=UTF-8"})
    public List<Homework> listHomework()
    {
        return homeworkService.listHomework();
    }


    @PostMapping(value = "/add",produces = {"application/json;charset=UTF-8"})
    public void addHomework(@RequestBody Homework homework){
        homeworkService.insertHomework(homework);
    }

    @PostMapping(value = "/remove/{homeworkId}",produces = {"application/json;charset=UTF-8"})
    public void removeHomework(@PathVariable(value="homeworkId") Integer homeworkId){
        homeworkService.deleteHomeworkById(homeworkId);
    }

    @PostMapping(value = "/edit",produces = {"application/json;charset=UTF-8"})
    public void editHomework(@RequestBody Homework homework){
        homeworkService.updateHomework(homework);
    }

      /*  List<Homework> listHomework(Integer Student_id);

    Homework selectHomeworkById(Integer Homework_id,Integer Student_id);
    int insertHomework(Homework Homework);
    int deleteHomeworkById(Integer Homework_id,Integer Student_id);
    int updateHomework(Homework homework) ;*/

      /*@GetMapping(value="/selectHomework/{studentId}/{homeworkId}", produces = {"application/json;charset=UTF-8"})
    public Homework selectHomework(@PathVariable(value="studentId") Integer studentId,@PathVariable(value="homeworkId") Integer homeworkId)
    {
        return homeworkService.selectHomeworkById(studentId,homeworkId);
    }
*/
}
