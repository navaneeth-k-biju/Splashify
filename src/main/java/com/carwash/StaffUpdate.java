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
@WebServlet("/staffUpdate")
public class StaffUpdate extends HttpServlet {

	private static final long serialVersionUID = 1L;
	

	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

	Connection con = null;
	PreparedStatement pst = null;

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USER, PASSWORD);

			int staffId = Integer.parseInt(request.getParameter("staff_id"));
			String fullName = request.getParameter("full_name");
			String address = request.getParameter("address");
			String phoneNo = request.getParameter("phone_no");
			String dob = request.getParameter("dob");
			String aadhar = request.getParameter("aadhar");

			pst = con.prepareStatement(
					"UPDATE staff SET full_name=?, address=?, phone_no=?, dob=?, aadhar=? WHERE staff_id=?");
			pst.setString(1, fullName);
			pst.setString(2, address);
			pst.setString(3, phoneNo);
			pst.setString(4, dob);
			pst.setString(5, aadhar);
			pst.setInt(6, staffId);

			int flag = pst.executeUpdate();

			if (flag > 0)
				response.sendRedirect("staffAdd");
			else
				response.sendRedirect("admin");

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
}
