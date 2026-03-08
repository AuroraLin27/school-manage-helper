package com.lin.mapper;

import com.lin.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("select * from t_users")
    List<User> selectAll();

    @Delete("delete from t_users where id = #{id}")
    void delete(int id);

    @Insert("insert into t_users (id,name,password,sex,birthday,registTime)\n" +
            "        values (#{id},#{name},#{password},#{sex},#{birthday},#{registTime})")
    void insert(User user);
    @Update("update t_users set name = #{name}, password = #{password} ,sex = #{sex} ,birthday = #{birthday} ,registTime = #{registTime}\n" +
            "        where id = #{id}")
    void update(User user);
}
