<%--
  Created by IntelliJ IDEA.
  User: Himejima Akeno
  Date: 2026/5/29
  Time: 17:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>添加学生</title>
</head>

<body>

<h1>添加学生</h1>

<form action="studentServlet?action=add" method="post">

  姓名：
  <input type="text" name="name">
  <br><br>

  班级ID：
  <input type="text" name="classId">
  <br><br>

  班级名称：
  <input type="text" name="className">
  <br><br>

  性别：
  <input type="text" name="sex">
  <br><br>

  年龄：
  <input type="text" name="age">
  <br><br>

  <input type="submit" value="添加">

</form>

</body>
</html>