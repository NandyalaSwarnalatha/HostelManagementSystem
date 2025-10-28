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
 * Servlet implementation class AllocateRoomServlet
 */
@WebServlet("/AllocateRoom")
public class AllocateRoomServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
	        throws ServletException, IOException {
	        
	        int studentId = Integer.parseInt(req.getParameter("studentId"));
	        int roomNo = Integer.parseInt(req.getParameter("roomNo"));

	        try (Connection con = DBUtil.getConnection()) {
	            PreparedStatement ps = con.prepareStatement(
	                "UPDATE student SET room_no=? WHERE student_id=?");
	            ps.setInt(1, roomNo);
	            ps.setInt(2, studentId);
	            ps.executeUpdate();

	            PreparedStatement ps2 = con.prepareStatement(
	                "UPDATE room SET allocated=allocated+1 WHERE room_no=?");
	            ps2.setInt(1, roomNo);
	            ps2.executeUpdate();

	            resp.sendRedirect("adminDashboard.jsp?msg=Room Allocated");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
