package com.lin.mapper;

import com.lin.entity.Teacher;
import org.apache.ibatis.annotations.*;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@Mapper
public interface TeacherMapper {
    //@Select("select * from teachers")

    //@Select("select * from teacher where id=#{id}}")
    //Teacher selectById(int teacherId);

    @Delete("delete from teacher where teacherId=#{teacherId}")
    int delete(int teacherId);

    @Insert("insert into teacher (teacherId,teacherName,subject,position,phoneNumber)values (#{teacherId},#{teacherName},#{subject},#{position},#{phoneNumber})")
    int  insert(Teacher teacher);
    @Update(" update teacher set teacherName=#{teacherName},subject=#{subject},position=#{position},phoneNumber=#{phoneNumber} where teacherId=#{teacherId}")
    int update(Teacher teacher);
    @Select("select * from teacher")
    List<Teacher> selectAll();



    // @Insert("insert into teacher(id,name,subject,position,phone_number)")

//    @Update("update teacher set teacherName=#{teacherName},subject=#{subject},position=#{position},phoneNumber=#{phoneNumber}" +
//              "where teacherId=#{teacherId}")


}
