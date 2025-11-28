package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/customerAdd")
public class CustomerAddingServlet extends HttpServlet {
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

			response.setContentType("text/html");
			PrintWriter out = response.getWriter();

			HttpSession session = request.getSession(false);
			String name = (String) session.getAttribute("user");

			out.println("<html><body>");
			out.println("<h1>Welcome " + name + "</h1><br>");
			out.println("<h2>Add Customer</h2><br>");
			
			out.println("<form method='post' action='customerSave'>");
			out.println("Flat : <select name='flat_id' required>");

			pst = con.prepareStatement("Select flat_id, flat_name from flat_details");
			rs = pst.executeQuery();

			int j = 1;
			while (rs.next()) {
				int id = rs.getInt("flat_id");
				String fname = rs.getString("flat_name");

				out.println("<option value='" + id + "'>" + j + " - " + fname + "</option>");
				j++;
			}
			out.println("</select><br><br>");

			
			out.println("Customer Name : <input type='text' name='customer_name' required/><br><br>");
			out.println("Flat No : <input type='text' name='flat_no' required/><br><br>");
			out.println("Phone : <input type='tel' name='customer_phone' maxlength='10' required/><br><br>");

			out.println("<input type='submit' value='Save'/>");
			out.println("</form><br>");
			

			// Display Existing Customers
			pst = con.prepareStatement("Select * from  customer_details");
			rs = pst.executeQuery();

			out.println("<table border='1'>");
			out.println("<tr>");
			out.println("<th>SL NO</th>");
			out.println("<th>CUSTOMER ID</th>");
			out.println("<th>FLAT ID</th>");
			out.println("<th>NAME</th>");
			out.println("<th>FLAT NO</th>");
			out.println("<th>PHONE</th>");
			out.println("<th>EDIT</th>");
			out.println("<th>DELETE</th>");
			out.println("</tr>");


			int i = 1;
			while (rs.next()) {
				out.println("<tr>");
				out.println("<td>" + i + "</td>");
				out.println("<td>" + rs.getInt("customer_id") + "</td>");
				out.println("<td>" + rs.getInt("flat_id") + "</td>");
				out.println("<td>" + rs.getString("customer_name") + "</td>");
				out.println("<td>" + rs.getString("flat_no") + "</td>");
				out.println("<td>" + rs.getString("customer_phone") + "</td>");

				out.println("<td><a href='CustomerEdit?cid=" + rs.getInt("customer_id") + "'>Edit</a></td>");
				out.println("<td><a href='customerDelete?cid=" + rs.getInt("customer_id") + "'>Delete</a></td>");
				out.println("</tr>");

				i++;
			}

			out.println("</table>");
			out.println("</body></html>");
			out.close();

		} catch (IOException | SQLException | ClassNotFoundException ex) {
			ex.printStackTrace();
		}
	}
}
