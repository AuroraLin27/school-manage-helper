package com.lin.entity;

import lombok.Data;

@Data
public class Parent {
    // 家长编号
    private Integer parentId;
    // 姓名
    private String parentName;
    // 学生编号
    private Integer studentId;
    // 电话号码
    private String phone;
    // 住址
    private String address;

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
