package com.student.service;

import com.student.mapper.UserMapper;
import com.student.pojo.User;
import com.student.until.SqlSessionFactoryUtils;
import com.student.pojo.User;
import com.student.until.SqlSessionFactoryUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.List;
//注册方法
public class UserService {
    SqlSessionFactory factory =
            SqlSessionFactoryUtils.getSqlSessionFactory();
    public User login(String username, String password){
        SqlSession sqlSession = factory.openSession();
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        User user = mapper.login(username,password);
        sqlSession.close();
        return user;
    }
    public boolean register(String username, String password){
        SqlSession sqlSession = factory.openSession();
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        User u = mapper.selectByUsername(username);
        if(u == null){
            //判断用户名是否存在
            mapper.register(username,password);
            sqlSession.commit();
        }
        sqlSession.close();
        return u == null;
    }
}