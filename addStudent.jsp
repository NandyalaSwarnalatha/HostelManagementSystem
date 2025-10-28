<%@ page language="java" %>
<html>
<head><title>Add Student</title></head>
<body>
    <h2>Add New Student</h2>
    <form action="AddStudent" method="post">
        Name: <input type="text" name="name" required><br>
        Email: <input type="email" name="email" required><br>
        Password: <input type="password" name="password" required><br>
        <input type="submit" value="Add Student">
    </form>
</body>
</html>