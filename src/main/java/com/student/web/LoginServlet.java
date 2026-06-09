package com.student.web;

import com.student.pojo.User;
import com.student.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {
    private UserService userService = new UserService();
    @Override
    protected void doGet (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String remember = request.getParameter("remember");
        User login = userService.login(username, password);
        if(login != null){
            //登录成功,跳转studentservlet
            if("1".equals(remember)){
                //勾选了记住，发送cookie
                //创建cookie
                Cookie c_username = new Cookie("username", username);
                Cookie c_password = new Cookie("password", password);
                //设置cookie的存活时间
                c_username.setMaxAge(Integer.MAX_VALUE);
                c_password.setMaxAge(Integer.MAX_VALUE);
            }
            HttpSession session = request.getSession();
            session.setAttribute("user",login);
            String contextPath = request.getContextPath();
            response.sendRedirect(contextPath + "/studentServlet?action=selectAll");
        }else{
            //登陆失败
            request.setAttribute("login_msg","用户名或密码错误");
            request.getRequestDispatcher("/login.jsp").forward(request,response);
        }
    }
    @Override
    protected void doPost (HttpServletRequest request,HttpServletResponse response)
        throws ServletException,IOException{
        doGet(request, response);
    }
}
