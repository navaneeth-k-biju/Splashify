package com.carwash;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/customerSave")
public class CustomerSaveServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try {
			Class.forName(DRIVER);
			Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

			
			int flatId = Integer.parseInt(request.getParameter("flat_id"));
			String name = request.getParameter("customer_name");
			String flatNo = request.getParameter("flat_no");
			String phone = request.getParameter("customer_phone");

			
			PreparedStatement pst = con.prepareStatement(
					"INSERT INTO customer_details(flat_id, customer_name, flat_no, customer_phone) VALUES (?, ?, ?, ?)");

			pst.setInt(1, flatId);
			pst.setString(2, name);
			pst.setString(3, flatNo);
			pst.setString(4, phone);

			int flag = pst.executeUpdate();

			if (flag > 0)
				response.sendRedirect("customerAdd");
			else
				response.sendRedirect("admin");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}
