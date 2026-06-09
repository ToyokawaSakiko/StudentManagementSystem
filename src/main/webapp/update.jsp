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
  <title>修改学生</title>
</head>

<body>

<h1>修改学生</h1>

<form action="studentServlet?action=update" method="post">

  <input type="hidden"
         name="userNo"
         value="${student.userNo}">

  学号：
  <input type="text"
         value="${student.userNo}"
         readonly>
  <br><br>

  姓名：
  <input type="text"
         name="name"
         value="${student.name}">
  <br><br>

  班级ID：
  <input type="text"
         name="classId"
         value="${student.classId}">
  <br><br>

  班级名称：
  <input type="text"
         name="className"
         value="${student.className}">
  <br><br>

  性别：
  <input type="text"
         name="sex"
         value="${student.sex}">
  <br><br>

  年龄：
  <input type="text"
         name="age"
         value="${student.age}">
  <br><br>

  <input type="submit" value="修改">

</form>

</body>
</html>