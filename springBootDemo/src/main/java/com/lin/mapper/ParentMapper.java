package com.lin.mapper;

import com.lin.entity.Parent;
import com.lin.entity.Student;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;


@Mapper
public interface ParentMapper {

    @Select("select * from Parent")
    List<Parent> listParent();

    @Insert("insert into Parent (parentId,studentId,parentName,phone,address)\n" +
            " values (#{parentId},#{studentId},#{parentName},#{phone},#{address})")
    int insert(Parent parent);

    @Delete("delete from Parent where parentId = #{parentId}")
    int delete(Integer parentId);

    @Update("update parent set parentId = #{parentId},studentId = #{studentId},parentName = #{parentName}, phone = #{phone} ,address= #{address}\n" +
            "where parentId = #{parentId}")
    int update(Parent parent);

}
