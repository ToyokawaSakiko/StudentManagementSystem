package com.student.mapper;

import com.student.pojo.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    User login(@Param("username")String username, @Param("password")String password);
    User selectByUsername(String name);
    int register(@Param("username")String username,@Param("password")String password);
}

