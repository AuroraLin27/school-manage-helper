package com.lin.entity;

import java.util.Date;

public class Homework {
    private Date commitTime;
    private String completionStatus;
    private Integer studentId;
    private Integer homeworkId;
    private String studentName;
    private String subject;

    // 省略getter和setter方法

    @Override
    public String toString() {
        return "Homework{" +
                "commitTime=" + commitTime +
                ", completionStatus='" + completionStatus + '\'' +
                ", studentId=" + studentId +
                ", homeworkId=" + homeworkId +
                ", studentName=" + studentName +
                ", subject='" + subject + '\'' +
                '}';
    }

    public Date getCommitTime() {
        return commitTime;
    }

    public void setCommitTime(Date commitTime) {
        this.commitTime = commitTime;
    }

    public String getCompletionStatus() {
        return completionStatus;
    }

    public void setCompletionStatus(String completionStatus) {
        this.completionStatus = completionStatus;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public Integer getHomeworkId() {
        return homeworkId;
    }

    public void setHomeworkId(Integer homeworkId) {
        this.homeworkId = homeworkId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
