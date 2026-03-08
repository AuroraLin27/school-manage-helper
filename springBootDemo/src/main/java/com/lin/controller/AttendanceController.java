package com.lin.controller;
import com.lin.entity.Attendance;
import com.lin.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {
    private final AttendanceService attendanceService;
    @Autowired
    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping(value = "/list",produces = {"application/json;charset=UTF-8"})
    public List<Attendance> listAttendance() {
        return attendanceService.listAttendance();
    }

    @PostMapping(value = "/add",produces = {"application/json;charset=UTF-8"})
    public void addAttendance(@RequestBody Attendance attendance){
        attendanceService.insertAttendance(attendance);
    }

    @PostMapping(value = "/remove/{attendanceId}",produces = {"application/json;charset=UTF-8"})
    public void removeAttendance(@PathVariable(value="attendanceId") int attendanceId){
        attendanceService.deleteAttendanceById(attendanceId);
    }

    @PostMapping(value = "/edit",produces = {"application/json;charset=UTF-8"})
    public void editAttendance(@RequestBody Attendance attendance){
        attendanceService.updateAttendance(attendance);
    }
}
