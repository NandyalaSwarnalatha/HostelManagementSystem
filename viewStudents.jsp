<%@ page language="java" import="java.sql.*,utils.DBUtil" %>
<%
    Connection con = DBUtil.getConnection();
    ResultSet rs = con.createStatement().executeQuery("SELECT * FROM student");
%>
<html>
<head><title>View Students</title></head>
<body>
    <h2>Student List</h2>
    <table border="1">
        <tr><th>ID</th><th>Name</th><th>Email</th><th>Room</th><th>Fee Status</th></tr>
        <% while(rs.next()) { %>
            <tr>
                <td><%= rs.getInt("student_id") %></td>
                <td><%= rs.getString("name") %></td>
                <td><%= rs.getString("email") %></td>
                <td><%= rs.getInt("room_no") %></td>
                <td><%= rs.getString("fee_status") %></td>
            </tr>
        <% } %>
    </table>
</body>
</html>