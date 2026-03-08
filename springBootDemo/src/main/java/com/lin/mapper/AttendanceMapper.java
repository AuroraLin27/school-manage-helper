package com.lin.mapper;
import com.lin.entity.Attendance;
import org.apache.ibatis.annotations.*;
import java.util.List;


@Mapper
public interface AttendanceMapper {
    // listAttendance 方法是正确的，不需要修改
    @Select("select attendance.attendanceId, attendance.studentId, student.studentName, attendance.date, attendance.status " +
            "from attendance " +
            "join student on student.studentId = attendance.studentId;")
    List<Attendance> listAttendance();

    // insertAttendance 方法需要修改，这里只包含对 attendance 表的插入
    @Insert("insert into attendance (attendanceId, date, status,studentId) values (#{attendanceId}, #{date}, #{status},#{studentId})")
    int insertAttendanceMain(Attendance attendance);

 /*  @Insert("insert into attendance (date, status) values (#{date,jdbcType=DATE}, #{status,jdbcType=VARCHAR})")
    @Options(useGeneratedKeys = true, keyProperty = "attendanceId", keyColumn = "attendanceId")
    int insertAttendanceMainWithoutId(Attendance attendance);*/
    /*@Insert("insert into attendance (date, status) values (#{date,jdbcType=DATE}, #{status,jdbcType=VARCHAR})")
    @Options(useGeneratedKeys = true, keyProperty = "attendanceId", keyColumn = "attendanceId")
    Attendance insertAttendanceMainWithoutId(Attendance attendance);*/
    // 新增一个方法来处理对 attend 表的插入
  /*  @Insert("insert into attend (attendanceId, studentId) values (#{attendanceId}, #{studentId})")
    int insertAttendanceDetail(Attendance attendance);*/

    // deleteAttendanceById 方法需要修正 SQL 语句
    @Delete("delete from attendance where attendanceId = #{attendanceId}")
    int deleteAttendanceFromMainTable(int attendanceId);

  /*  @Delete("delete from attend where attendanceId = #{attendanceId}")
    int deleteAttendanceFromDetailTable(int attendanceId);*/

    // updateAttendance 方法需要修正，这里只包含对 attendance 表的更新
    @Update("update attendance set date = #{date}, status = #{status} ,studentId=#{studentId} where attendanceId = #{attendanceId}")
    int updateAttendanceMain(Attendance attendance);

    // 如果需要更新 attend 表，可以新增一个方法
   /* @Update("update attend set studentId = #{studentId} where attendanceId = #{attendanceId}")
    int updateAttendanceDetail(Attendance attendance);*/
}