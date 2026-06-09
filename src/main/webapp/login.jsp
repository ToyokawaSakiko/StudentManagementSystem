<%--
  Created by IntelliJ IDEA.
  User: Himejima Akeno
  Date: 2026/6/4
  Time: 14:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/CSS/style.css">
</head>
<body>
<div class="login-container">
    <h2 class = "login-title">
    用户登录
    </h2>

    <div class="err-msg">
        ${login_msg}
    </div>
    <form action="${pageContext.request.contextPath}/loginServlet" method="post">
        <div class="form-item">
            <label>
                用户名：
            </label>
            <input type="text" name="username" value="${cookie.username.value}">
        </div>
        <div class="form-item">
            <label>
                密码:
            </label>
            <input type="password" name="password" value="${cookie.password.value}">
            <div class="remember-box">
                <input type="checkbox" name="remember" value="1">
                <label>记住我</label>
            </div>
            <button type ="submit" class="btn-login">
                登录
            </button>
        </div>
    </form>
    <div class="link-area">
        <a href="${pageContext.request.contextPath}/register.jsp">没有账号？去注册</a>
    </div>
</div>

</body>
</html>
