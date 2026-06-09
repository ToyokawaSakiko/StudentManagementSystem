<%--
  Created by IntelliJ IDEA.
  User: Himejima Akeno
  Date: 2026/5/29
  Time: 17:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>学生管理系统</title>
    <link rel="stylesheet" href="CSS/style.css">
</head>


<body>
<div class="container">
<h1>学生信息</h1>
</div>

<a href="add.jsp" class="btn-add">添加学生</a>
<hr>
<div class="search-card">
<form action="studentServlet" method="get">
    <input type = "hidden" name = "action" value = "selectById">
    学籍号:
    <input type = "text" name = "userNo">
    <br>
    <input type = "submit" value = "查询" class="btn">
</form>
</div>
<hr>
<div class="search-card">
<form action="studentServlet" method="get">
    <input type ="hidden" name = "action" value = "selectByCondition">
    姓名:
    <input type="text" name="name">
    班级ID:
    <input type="text" name="classId">
    班级名称:
    <input type="text" name="className">
    性别:
    <select name = "sex">
        <option value="">请选择</option>
        <option value="男">男</option>
        <option value="女">女</option>
    </select>
    年龄:
    <input type="text" name="age">
    <br>
    <input type ="submit" value="查询" class="btn">
</form>
</div>
<table class="student-table">

    <tr>
        <th>学号</th>
        <th>姓名</th>
        <th>班级ID</th>
        <th>班级名称</th>
        <th>性别</th>
        <th>年龄</th>
        <th>操作</th>
    </tr>

    <c:forEach items="${students}" var="s">

        <tr>

            <td>${s.userNo}</td>
            <td>${s.name}</td>
            <td>${s.classId}</td>
            <td>${s.className}</td>
            <td>${s.sex}</td>
            <td>${s.age}</td>

            <td>

                <a href="studentServlet?action=selectById&userNo=${s.userNo}">
                    修改
                </a>

                <a href="studentServlet?action=delete&userNo=${s.userNo}">
                    删除
                </a>

            </td>

        </tr>

    </c:forEach>

</table>

</body>
</html>
