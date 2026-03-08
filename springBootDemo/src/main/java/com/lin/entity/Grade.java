package com.lin.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Grade {

    private int gradeId;
    private int studentId;
    private String subject;
    private Date examTime;
    private int score;
    private String studentName;
}
