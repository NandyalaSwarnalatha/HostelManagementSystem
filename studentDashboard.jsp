<%@ page language="java" import="java.sql.*,utils.DBUtil" %>
<%
    String email = (String) session.getAttribute("student");
    if(email == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    Connection con = DBUtil.getConnection();
    PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE email=?");
    ps.setString(1, email);
    ResultSet rs = ps.executeQuery();
    rs.next();
%>
<html>
<head><title>Student Dashboard</title></head>
<body>
    <h2>Welcome <%= rs.getString("name") %></h2>
    <p>Email: <%= rs.getString("email") %></p>
    <p>Room No: <%= rs.getInt("room_no") %></p>
    <p>Fee Status: <%= rs.getString("fee_status") %></p>
    <a href="logout">Logout</a>
</body>
</html>