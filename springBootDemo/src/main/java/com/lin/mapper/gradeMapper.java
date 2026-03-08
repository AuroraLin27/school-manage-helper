package com.lin.mapper;

import com.lin.entity.Grade;
import com.lin.entity.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface gradeMapper {

    @Select("select grade.*,student.studentName from Grade grade JOIN Student student ON grade.studentId=student.studentId")
    List<Grade> listGrade();
    @Select( "select grade.*,student.studentName from Grade grade JOIN Student student ON grade.studentId=student.studentId where grade.gradeId =#{gradeId}")
    Grade selectGradeById(Integer gradeId);
    @Insert("insert into Grade (gradeId,studentId,subject,examTime,score)\n" +
            "        values (#{gradeId},#{studentId},#{subject},#{examTime},#{score})")
    int insertGrade(Grade grade);
    @Delete("delete from Grade where gradeId = #{gradeId}")
    int deleteGradeById(Integer gradeId);
    @Update("update Grade set studentId = #{studentId},  subject= #{subject} , examTime= #{examTime}, score= #{score}\n" +
            "        where gradeId = #{gradeId}")
    int updateGrade(Grade grade);
    @Select("select grade.*,student.studentName from Grade grade JOIN Student student ON grade.studentId=student.studentId")
    List<Grade>  selectAll();
    @Select("select grade.*,student.studentName from Grade grade JOIN Student student ON grade.studentId=student.studentId where grade.gradeId =#{gradeId}")
    Grade findById();
}
