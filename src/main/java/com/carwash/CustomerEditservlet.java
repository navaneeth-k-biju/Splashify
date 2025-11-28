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
@WebServlet("/CustomerEdit")
public class CustomerEditservlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USER, PASSWORD);
			
			String id = request.getParameter("cid");  
			int cid = Integer.parseInt(id);

			HttpSession session = request.getSession(false);
			String name = (String)session.getAttribute("user");

			pst = con.prepareStatement("select * from customer_details where customer_id = ?");
			pst.setInt(1, cid);
			rs = pst.executeQuery();

			response.setContentType("text/html");
			PrintWriter out = response.getWriter();

			
			
			out.println("<html><body>");
			out.println("<h1> Customer Update </h1><br>");
			out.println("<a href='customerAdd'>Back to Customer List</a><br><br>");

			out.println("<form name='customer' method='post' action='customerUpdate'>");

			if (rs.next()) {
				out.println("<input type='hidden' name='customer_id' value='" + rs.getInt(1) + "' />");
				out.println("Customer Name : <input type='text' name='customer_name' value='" + rs.getString(3) + "' /><br><br>");
				out.println("Flat No : <input type='text' name='flat_no' value='" + rs.getString(4) + "' /><br><br>");
				out.println("Phone : <input type='text' name='customer_phone' value='" + rs.getString(5) + "' /><br><br>");
			}

			out.println("<input type='submit' value='Update' />");
			out.println("</form>");
			out.println("</body></html>");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}











