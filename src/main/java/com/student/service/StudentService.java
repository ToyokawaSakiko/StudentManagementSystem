package com.student.service;

import com.student.mapper.StudentTeacherMapper;
import com.student.pojo.StudentTeacher;
import com.student.until.SqlSessionFactoryUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.List;

public class StudentService {
    /*查询全部*/
    public List<StudentTeacher>selectAll(){
        SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
        //2.获取SqlSession对象
        SqlSession sqlSession = factory.openSession();
        //3.获取Mapper
        StudentTeacherMapper mapper = sqlSession.getMapper(StudentTeacherMapper.class);
        //4.调用方法
        List<StudentTeacher>Students =mapper.selectAll();
        sqlSession.close();
        return Students;
    }
    /*根据id查询*/
    public StudentTeacher selectById(Long userNo) {
        SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
        SqlSession sqlSession = factory.openSession();
        StudentTeacherMapper mapper =
                sqlSession.getMapper(StudentTeacherMapper.class);
        StudentTeacher student = mapper.selectById(userNo);
        sqlSession.close();
        return student;
    }
    /*模糊查找*/
    public List<StudentTeacher> selectByCondition(StudentTeacher condition){
        SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
        SqlSession sqlSession = factory.openSession();
        StudentTeacherMapper mapper = sqlSession.getMapper(StudentTeacherMapper.class);
        List<StudentTeacher> list = mapper.selectByCondition(condition);
        sqlSession.close();
        return list;
    }
    /*添加*/
    public void add(StudentTeacher studentTeacher){
        SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
        SqlSession sqlSession = factory.openSession();
        StudentTeacherMapper mapper = sqlSession.getMapper(StudentTeacherMapper.class);
        Long maxUserNo = mapper.selectMaxUserNo();
        if(maxUserNo == null){
            maxUserNo = 202604030000L;
        }
        studentTeacher.setUserNo(maxUserNo + 1);
        mapper.insert(studentTeacher);
        sqlSession.commit();
        sqlSession.close();
    }
    /*修改*/
    public void update(StudentTeacher studentTeacher){
        SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
        SqlSession sqlSession = factory.openSession();
        StudentTeacherMapper mapper = sqlSession.getMapper(StudentTeacherMapper.class);
        mapper.update(studentTeacher);
        sqlSession.commit();
        sqlSession.close();
    }
    /*删除*/
    public void deleteById(Long userNo){
        SqlSessionFactory factory = SqlSessionFactoryUtils.getSqlSessionFactory();
        SqlSession sqlSession = factory.openSession();
        StudentTeacherMapper mapper = sqlSession.getMapper(StudentTeacherMapper.class);
        mapper.deleteById(userNo);
        sqlSession.commit();
        sqlSession.close();
    }
}
