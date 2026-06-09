package com.student.mapper;

import com.student.pojo.StudentTeacher;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface StudentTeacherMapper {
    List<StudentTeacher> selectAll();

    StudentTeacher selectById(Long userNo);

    List<StudentTeacher>selectByCondition(StudentTeacher studentTeacher);

    int insert(StudentTeacher studentTeacher);
    Long selectMaxUserNo();

    int update(StudentTeacher studentTeacher);

    int deleteById(Long userNo);
}
