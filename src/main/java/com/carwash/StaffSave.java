package com.carwash;

import java.io.IOException;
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

@WebServlet("/staffSave")
public class StaffSave extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

    Connection con = null;
    PreparedStatement pst = null;
    PreparedStatement pstGetName = null;
    ResultSet rs = null;

    public void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            // Get form parameters
            int userId = Integer.parseInt(request.getParameter("user_id"));
            String address = request.getParameter("address");
            String phoneNo = request.getParameter("phone_no");
            String dob = request.getParameter("dob");
            String aadhar = request.getParameter("aadhar");

            // Get user_name from login table
            pstGetName = con.prepareStatement("SELECT user_name FROM login WHERE user_id = ?");
            pstGetName.setInt(1, userId);
            rs = pstGetName.executeQuery();

            String fullName = "";
            if (rs.next()) {
                fullName = rs.getString("user_name");
            }

            // Insert into staff table
            pst = con.prepareStatement(
                "INSERT INTO staff (user_id, full_name, address, phone_no, dob, aadhar) VALUES (?, ?, ?, ?, ?, ?)"
            );
            
            pst.setInt(1, userId);
            pst.setString(2, fullName);
            pst.setString(3, address);
            pst.setString(4, phoneNo);
            pst.setString(5, dob);
            pst.setString(6, aadhar);

            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                response.sendRedirect("staffAdd");
            } else {
                response.getWriter().println("Failed to add staff. Please try again.");
            }

        } catch (SQLException | ClassNotFoundException | NumberFormatException ex) {
            ex.printStackTrace();
            response.getWriter().println("Error: " + ex.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstGetName != null) pstGetName.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}