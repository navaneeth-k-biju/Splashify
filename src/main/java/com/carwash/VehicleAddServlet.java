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

@WebServlet("/vehicleAdd")
public class VehicleAddServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String name = (String) session.getAttribute("user");

        out.println("<html><body>");
        out.println("<h1>Welcome " + name + "</h1>");
        out.println("<h2>Add Vehicle</h2><br>");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            
            out.println("<form method='post' action='vehicleSave'>");

            
            out.println("Customer : <select name='customer_id' required>");

            PreparedStatement pst = con.prepareStatement(
                    "SELECT customer_id, customer_name FROM customer_details");
            ResultSet rs = pst.executeQuery();

            int j = 1;
            while (rs.next()) {
                int cid = rs.getInt("customer_id");
                String cname = rs.getString("customer_name");

                out.println("<option value='" + cid + "'>" + j + " - " + cname + "</option>");
                j++;
            }

            out.println("</select><br><br>");

            
            out.println("Vehicle Type : ");
            out.println("<select name='vehicle_type' required>");
            out.println("<option value='car'>Car</option>");
            out.println("<option value='bike'>Bike</option>");
            out.println("<option value='other'>Other</option>");
            out.println("</select><br><br>");

            
            out.println("Vehicle Number : <input type='text' name='vehicle_no' required/><br><br>");

            out.println("<input type='submit' value='Save Vehicle'/>");
            out.println("</form><br>");
            
            pst = con.prepareStatement("SELECT * FROM vehicle_details");
            rs = pst.executeQuery();

            out.println("<table border='1'>");
            out.println("<tr>"
                    + "<th>SL NO</th>"
                    + "<th>VEHICLE ID</th>"
                    + "<th>CUSTOMER ID</th>"
                    + "<th>VEHICLE TYPE</th>"
                    + "<th>VEHICLE NO</th>"
                    + "<th>ACTION</th>"
                    + "<th>ACTION</th>"
                    + "</tr>");

            int i = 1;
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + i + "</td>");
                out.println("<td>" + rs.getInt("vehicle_id") + "</td>");
                out.println("<td>" + rs.getInt("customer_id") + "</td>");
                out.println("<td>" + rs.getString("vehicle_type") + "</td>");
                out.println("<td>" + rs.getString("vehicle_no") + "</td>");
                out.println("<td><a href='vehiclaEdit?vid=" + rs.getInt("vehicle_id") + "'>Edit</a></td>");
				out.println("<td><a href='vehicleDelete?vid=" + rs.getInt("vehicle_id") + "'>Delete</a></td>");
                out.println("</tr>");
                i++;
            }

            out.println("</table>");
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            
        }

        out.println("</body></html>");
    }
}
