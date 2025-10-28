package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.DBUtil;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
		        throws ServletException, IOException {
		        
		        String email = req.getParameter("email");
		        String pass = req.getParameter("password");
		        String role = req.getParameter("role");

		        try (Connection con = DBUtil.getConnection()) {
		            if ("admin".equals(role)) {
		                PreparedStatement ps = con.prepareStatement(
		                    "SELECT * FROM admin WHERE username=? AND password=?");
		                ps.setString(1, email);
		                ps.setString(2, pass);
		                ResultSet rs = ps.executeQuery();
		                if (rs.next()) {
		                    req.getSession().setAttribute("admin", email);
		                    resp.sendRedirect("adminDashboard.jsp");
		                } else {
		                    resp.sendRedirect("login.jsp?error=Invalid Admin Login");
		                }
		            } else {
		                PreparedStatement ps = con.prepareStatement(
		                    "SELECT * FROM student WHERE email=? AND password=?");
		                ps.setString(1, email);
		                ps.setString(2, pass);
		                ResultSet rs = ps.executeQuery();
		                if (rs.next()) {
		                    req.getSession().setAttribute("student", email);
		                    resp.sendRedirect("studentDashboard.jsp");
		                } else {
		                    resp.sendRedirect("login.jsp?error=Invalid Student Login");
		                }
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
}
