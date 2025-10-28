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

/**
 * Servlet implementation class AddStudentServlet
 */
@WebServlet("/AddStudent")
public class AddStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
            
            String name = req.getParameter("name");
            String email = req.getParameter("email");
            String pass = req.getParameter("password");

            try (Connection con = DBUtil.getConnection()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student(name,email,password) VALUES(?,?,?)");
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, pass);
                ps.executeUpdate();
                resp.sendRedirect("adminDashboard.jsp?msg=Student Added");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

}
