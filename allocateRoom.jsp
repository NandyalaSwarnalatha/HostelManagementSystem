<%@ page language="java" import="java.sql.*,utils.DBUtil" %>
<%
    Connection con = DBUtil.getConnection();
    ResultSet students = con.createStatement().executeQuery("SELECT * FROM student WHERE room_no IS NULL");
    ResultSet rooms = con.createStatement().executeQuery("SELECT * FROM room WHERE allocated < capacity");
%>
<html>
<head><title>Allocate Room</title></head>
<body>
    <h2>Allocate Room</h2>
    <form action="AllocateRoom" method="post">
        Student:
        <select name="studentId">
            <% while(students.next()) { %>
                <option value="<%= students.getInt("student_id") %>">
                    <%= students.getString("name") %>
                </option>
            <% } %>
        </select><br>
        Room:
        <select name="roomNo">
            <% while(rooms.next()) { %>
                <option value="<%= rooms.getInt("room_no") %>">
                    <%= rooms.getInt("room_no") %>
                </option>
            <% } %>
        </select><br>
        <input type="submit" value="Allocate">
    </form>
</body>
</html>