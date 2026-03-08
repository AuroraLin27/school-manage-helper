package com.lin.mapper;

import com.lin.entity.Student;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@Mapper
public interface StudentMapper {


    @Select("select * from Student")
    List<Student> listStudent();

    @Select( "select * from Student where studentId =#{studentId}")
    Student selectStudentById(Integer studentId);

    @Insert("insert into Student (studentId,studentName,sex,studentClass)\n" +
            "        values (#{studentId},#{studentName},#{sex},#{studentClass})")
    int insertStudent(Student student);

    @Delete("delete from Student where studentId = #{studentId}")
    int deleteStudentById(Integer studentId);

    @Update("update Student set studentName = #{studentName}, sex = #{sex} ,studentClass= #{studentClass}\n" +
            "        where studentId = #{studentId}")
    int updateStudent( Student student);

    @Select("select * from Student")
    List<Student> selectAll();

    @Select("select *from Student where studentId=#{studentId}")
    Student findById();
}