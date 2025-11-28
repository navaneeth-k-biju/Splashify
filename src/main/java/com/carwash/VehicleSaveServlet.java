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

@WebServlet("/vehicleSave")
public class VehicleSaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            int customerId = Integer.parseInt(request.getParameter("customer_id"));
            String vehicleType = request.getParameter("vehicle_type");
            String vehicleNo = request.getParameter("vehicle_no");

            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO vehicle_details (customer_id, vehicle_type, vehicle_no) VALUES (?, ?, ?)");

            pst.setInt(1, customerId);
            pst.setString(2, vehicleType);
            pst.setString(3, vehicleNo);

            int flag = pst.executeUpdate();

            con.close();

            if (flag > 0) {
                response.sendRedirect("vehicleAdd");
            } else {
                response.sendRedirect("admin");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}

