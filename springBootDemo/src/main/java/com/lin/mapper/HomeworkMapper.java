package com.lin.mapper;
import com.lin.entity.Homework;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface HomeworkMapper {


//    List<Homework> selectHomework(Integer student_id, Integer Homework_id);
//    Homework selectAll(Integer student_id);
//    int insertStudent(Homework homework);
//    int deleteStudentById(Integer id);
//    int updateStudent(Homework homework);

    // @Select("select * from Homework where Student_id=#{Student_id}")

    // List<Homework> listHomework(Integer studentId);

    //Homework selectHomeworkById(Integer homeworkId,Integer studentId);

    @Select("     select h.*,s.studentName as studentName\n" +
            "        from homework h\n" +
            "        join student s on h.studentId=s.studentId")
    List<Homework> listHomework();
  @Insert("insert into homework (homeworkId,studentId,subject,commitTime,completionStatus) " +
            "values (#{homeworkId},#{studentId},#{subject},#{commitTime},#{completionStatus})")
    int insertHomework(Homework homework);
 @Delete("delete from homework where homeworkId=#{homeworkId}")
    int deleteHomeworkById(Integer homeworkId);
   @Update("  update homework set studentId=#{studentId},completionStatus=#{completionStatus},commitTime=#{commitTime},subject=#{subject} where homeworkId=#{homeworkId}")
    int updateHomework(Homework homework) ;

}
