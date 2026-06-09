<%--
  Created by IntelliJ IDEA.
  User: Himejima Akeno
  Date: 2026/6/4
  Time: 15:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/CSS/style.css">"
</head>
<body>
    <div class="login-container">
        <h2 class="login-title">
            用户注册
        </h2>
        <div class="ess_msg">
            ${register_msg}
        </div>
        <form action="${pageContext.request.contextPath}com/student/web/RegisterServlet.java"
        method ="post">
        <div class="form-item">
            <label>用户名</label>
            <input type="text" name="username" required>
        </div>
            <div class="form-item">
                <label>密码</label>
                <input type ="password" name="password" required>
            </div>
            <div class="link-area">
                <a href="${pageContext.request.contextPath}/login.jsp">
                    已有账号？请返回登录
                </a>
            </div>
        </form>
    </div>
</body>
</html>
