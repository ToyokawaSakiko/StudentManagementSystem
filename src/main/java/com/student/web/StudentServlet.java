package com.student.web;

import com.student.pojo.StudentTeacher;
import com.student.pojo.User;
import com.student.service.StudentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/studentServlet")
public class StudentServlet extends HttpServlet {

    private StudentService service = new StudentService();

    // 1. doPost 专门接收【表单提交】的 add 和 update
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if(user == null){
            response.sendRedirect(
                    request.getContextPath()
                            + "/login.jsp");
            return;
        }
        String action = request.getParameter("action");
        if ("add".equals(action)) {
            add(request, response); // 修正了点号
        } else if ("update".equals(action)) {
            update(request, response);
        }
    }

    // 2. doGet 专门接收【普通访问和超链接】的 selectAll, selectById, delete
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if(user == null){
            response.sendRedirect(
                    request.getContextPath()
                            + "/login.jsp");
            return;
        }
        String action = request.getParameter("action");
        if ("selectAll".equals(action)) {
            selectAll(request, response);
        } else if ("selectById".equals(action)) {
            selectById(request, response);
        } else if ("delete".equals(action)) {
            delete(request, response);
        }
        else if ("selectByCondition".equals(action)) {
            selectByCondition(request, response);
        }
    }

    // 查询全部
    public void selectAll(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<StudentTeacher> students = service.selectAll();
        request.setAttribute("students", students);
        // 确保你的 webapp 目录下叫 student.jsp
        request.getRequestDispatcher("/student.jsp").forward(request, response);
    }

    // 根据id查询
    public void selectById(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userNo = request.getParameter("userNo");
        StudentTeacher student =
                service.selectById(Long.valueOf(userNo));
        request.setAttribute("student", student);
        request.getRequestDispatcher("/update.jsp")
                .forward(request, response);
    }
    //模糊查询
    public void selectByCondition(HttpServletRequest request, HttpServletResponse response)
        throws ServletException,IOException{
        String name = request.getParameter("name");
        String classId = request.getParameter("classId");
        String className = request.getParameter("className");
        String sex = request.getParameter("sex");
        String age = request.getParameter("age");
        StudentTeacher condition = new StudentTeacher();
        condition.setName(name);
        condition.setClassName(className);
        condition.setSex(sex);
        if(classId != null && !classId.equals("")){
            condition.setClassId(Integer.parseInt(classId));
        }
        if(age !=  null && !age.equals("")){
            condition.setAge(Integer.parseInt(age));
        }
        List<StudentTeacher> students = service.selectByCondition(condition);
        request.setAttribute("students", students);
        request.getRequestDispatcher("/student.jsp")
        .forward(request, response);
    }

    // 添加
    public void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        int classId = Integer.parseInt(request.getParameter("classId"));
        String className = request.getParameter("className");
        String sex = request.getParameter("sex");
        int age = Integer.parseInt(request.getParameter("age"));

        StudentTeacher student = new StudentTeacher();
        student.setName(name);
        student.setClassId(classId);
        student.setClassName(className);
        student.setSex(sex); // 此时 sex 不再报红线
        student.setAge(age);

        service.add(student);
        // 加上 getContextPath() 确保重定向绝对安全
        response.sendRedirect(request.getContextPath() + "/studentServlet?action=selectAll");
    }

    // 修改
    public void update(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // 修改必须获取 id，才知道改的是谁
        Long userNo = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        int classId = Integer.parseInt(request.getParameter("classId")); // 修正为 parseInt
        String className = request.getParameter("className");
        String sex = request.getParameter("sex");
        int age = Integer.parseInt(request.getParameter("age")); // 修正为 parseInt

        StudentTeacher student = new StudentTeacher();
        student.setUserNo(userNo);
        student.setName(name);
        student.setClassId(classId);
        student.setClassName(className);
        student.setSex(sex);
        student.setAge(age);

        service.update(student);
        response.sendRedirect(request.getContextPath() + "/studentServlet?action=selectAll");
    }

    // 删除
    public void delete(HttpServletRequest request, HttpServletResponse response) // 修正了参数顺序
            throws ServletException, IOException {
        String userNo = request.getParameter("userNo");
        service.deleteById(Long.parseLong(userNo));
        response.sendRedirect(request.getContextPath() + "/studentServlet?action=selectAll");
    }
}