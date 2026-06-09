<%--
  Created by IntelliJ IDEA.
  User: Himejima Akeno
  Date: 2026/5/29
  Time: 17:26
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>

  <title>欢迎页面</title>

  <style>

    body{

      text-align:center;
      margin-top:120px;
      font-family:微软雅黑;

    }

    h1{

      color:blue;

    }

    a{

      text-decoration:none;
      font-size:24px;

    }

  </style>

</head>

<body>

<h1>欢迎进入学生管理系统</h1>

<br><br>

<a href="studentServlet?action=selectAll">
  进入系统
</a>

</body>
</html>
