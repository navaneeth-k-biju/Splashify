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
@WebServlet("/customerUpdate")
public class CustomerUpdateServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	
	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

	Connection con = null;
	PreparedStatement pst = null;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USER, PASSWORD);

			int cid = Integer.parseInt(request.getParameter("customer_id"));
			String customerName = request.getParameter("customer_name");
			String flatNo = request.getParameter("flat_no");
			String phone = request.getParameter("customer_phone");

			pst = con.prepareStatement("update customer_details set customer_name=?, flat_no=?, customer_phone=? where customer_id=?");
			pst.setString(1, customerName);
			pst.setString(2, flatNo);
			pst.setString(3, phone);
			pst.setInt(4, cid);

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
