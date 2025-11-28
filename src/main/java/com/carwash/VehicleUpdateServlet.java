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

@WebServlet("/vehicleUpdate")
public class VehicleUpdateServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            int vid = Integer.parseInt(request.getParameter("vehicle_id"));
            String vehicle_type = request.getParameter("vehicle_type");
            String vehicle_no = request.getParameter("vehicle_no");

            PreparedStatement pst = con.prepareStatement(
                    "UPDATE vehicle_details SET  vehicle_type=?, vehicle_no=? WHERE vehicle_id=?");

            
            pst.setString(1, vehicle_type);
            pst.setString(2, vehicle_no);
            pst.setInt(3, vid);

            pst.executeUpdate();

            con.close();

            response.sendRedirect("vehicleAdd");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
