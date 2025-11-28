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
import javax.servlet.http.HttpSession;
@WebServlet("/staffEdit")
public class StaffEditServlet extends HttpServlet {

	
	private static final long serialVersionUID = 1L;
	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USER, PASSWORD);

			String id = request.getParameter("sid");
			int sid = Integer.parseInt(id);

			pst = con.prepareStatement("select * from staff where staff_id = ?");
			pst.setInt(1,sid);
			rs = pst.executeQuery();

			response.setContentType("text/html");
			PrintWriter out = response.getWriter();

			HttpSession session = request.getSession(false);
			String name = (String) session.getAttribute("user");

			//out.println("<html><body>");
			//out.println("<a href='staffAdd'>Staff</a><br>");
			//out.println("<a href='logout'>Logout</a><br><br>");

			out.println("<h1>Edit Staff Details</h1><br>");
			out.println("<form name='staff' method='post' action='staffUpdate'>");

			while (rs.next()) {
				out.println("<input type='hidden' name='staff_id' value='" + rs.getInt("staff_id") + "'/>");
				out.println("Full Name : <input type='text' name='full_name' value='" + rs.getString("full_name") + "'/><br><br>");
				out.println("Address : <input type='text' name='address' value='" + rs.getString("address") + "'/><br><br>");
				out.println("Phone No : <input type='tel' name='phone_no' value='" + rs.getString("phone_no") + "'/><br><br>");
				out.println("DOB : <input type='date' name='dob' value='" + rs.getString("dob") + "'/><br><br>");
				out.println("Aadhar : <input type='text' name='aadhar' value='" + rs.getString("aadhar") + "'/><br><br>");
			}

			out.println("<input type='submit' value='Update'/>");
			out.println("</form>");
			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

}
