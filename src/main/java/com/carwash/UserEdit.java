package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/userEdit")
public class UserEdit extends HttpServlet {

	private static final long serialVersionUID = 1L;
	 final String DRIVER = "com.mysql.cj.jdbc.Driver";
	    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	    final String USER = "root";
		final String PASSWORD = "Navaneeth@2003";

	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        int userId = Integer.parseInt(request.getParameter("uid"));
	        PrintWriter out = response.getWriter();
	        response.setContentType("text/html");

	        try {
	            Class.forName(DRIVER);
	            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
	            PreparedStatement pst = con.prepareStatement("select * from login where user_id=?");
	            pst.setInt(1, userId);
	            ResultSet rs = pst.executeQuery();

	            if (rs.next()) {
	                out.println("<html><body>");
	                out.println("<h2>Edit User</h2>");
	                out.println("<form method='post' action='userUpdate'>");
	                out.println("<input type='hidden' name='user_id' value='" + rs.getInt("user_id") + "'/>");
	                out.println("Username: <input type='text' name='user_name' value='" + rs.getString("user_name") + "' required/><br><br>");
	                out.println("Password: <input type='password' name='user_password' value='" + rs.getString("user_password") + "' required/><br><br>");
	                out.println("Role: <select name='user_role'>");
	                String role = rs.getString("user_role");
	                out.println("<option value='staff'" + ("staff".equals(role) ? " selected" : "") + ">Staff</option>");
	                out.println("<option value='admin'" + ("admin".equals(role) ? " selected" : "") + ">Admin</option>");
	                out.println("</select><br><br>");
	                out.println("<input type='submit' value='Update User'/>");
	                out.println("</form>");
	                out.println("</body></html>");
	            }

	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	
	

}
