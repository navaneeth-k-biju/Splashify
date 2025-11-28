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

@WebServlet("/vehiclaEdit")
public class VehicleEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int vid = Integer.parseInt(request.getParameter("vid"));

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement pst = con.prepareStatement(
                    "SELECT * FROM vehicle_details WHERE vehicle_id=?");
            pst.setInt(1, vid);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                out.println("<html><body>");
                out.println("<h2>Edit Vehicle</h2>");

                out.println("<form method='post' action='vehicleUpdate'>");
                out.println("<input type='hidden' name='vehicle_id' value='" + vid + "'>");

                

                out.println("Vehicle Type: <input type='text' name='vehicle_type' value='" +
                        rs.getString("vehicle_type") + "' required/><br><br>");

                out.println("Vehicle No : <input type='text' name='vehicle_no' value='" +
                        rs.getString("vehicle_no") + "' required/><br><br>");

                out.println("<input type='submit' value='Update Vehicle'/>");
                out.println("</form>");

                out.println("</body></html>");
            }

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
