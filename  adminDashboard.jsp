<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
 <h2>Welcome Admin</h2>
    <a href="addStudent.jsp">Add Student</a> | 
    <a href="allocateRoom.jsp">Allocate Room</a> | 
    <a href="viewStudents.jsp">View Students</a> | 
    <a href="logout">Logout</a>
    <br><br>
        <p style="color:green;"><%= request.getParameter("msg") != null ? request.getParameter("msg") : "" %></p>
</body>
</html>