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

@WebServlet("/staffAdd")
public class StaffAddingServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

    Connection con = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    ResultSet rsStaff = null;
    int i = 1;

    public void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            // Get staff users from login table for dropdown
            pst = con.prepareStatement("SELECT user_id, user_name FROM login WHERE user_role = 'staff'");
            rs = pst.executeQuery();

            // Get existing staff records
            PreparedStatement pstStaff = con.prepareStatement(
                "SELECT s.*, l.user_name FROM staff s " +
                "INNER JOIN login l ON s.user_id = l.user_id"
            );
            rsStaff = pstStaff.executeQuery();

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            HttpSession session = request.getSession(false);
            String name = (String) session.getAttribute("user");

            out.println("<html><body>");
            out.println("<h1>Welcome " + name + "</h1><br><br>");

            out.println("<h1>Staff Details</h1><br>");
            out.println("<form name='staff' method='post' action='staffSave'>");
            
            // Combo box for staff selection
            out.println("Select Staff User: <select name='user_id' required>");
            out.println("<option value=''>-- Select Staff --</option>");
            
            while (rs.next()) {
                int userId = rs.getInt("user_id");
                String userName = rs.getString("user_name");
                out.println("<option value='" + userId + "'>" + userName + "</option>");
            }
            
            out.println("</select><br><br>");
            
            out.println("Staff Address: <input type='text' name='address' required/><br><br>");
            out.println("Staff Phone: <input type='tel' name='phone_no' placeholder='e.g. 9856776566' maxlength='10' required/><br><br>");
            out.println("Staff DOB: <input type='date' name='dob' required/><br><br>");
            out.println("Aadhar No: <input id='aadhar' name='aadhar' type='text' inputmode='numeric' placeholder='xxxx xxxx xxxx' maxlength='14' required/><br><br>");
            out.println("<input type='submit' value='Save'/>");
            out.println("</form><br>");

            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>SL NO</th>");
            out.println("<th>STAFF ID</th>");
            out.println("<th>USER ID</th>");
            out.println("<th>FULL NAME</th>");
            out.println("<th>STAFF ADDRESS</th>");
            out.println("<th>STAFF PHONE</th>");
            out.println("<th>STAFF DOB</th>");
            out.println("<th>AADHAR NO</th>");
            out.println("<th>EDIT</th>");
            out.println("<th>DELETE</th>");
            out.println("</tr>");

            while (rsStaff.next()) {
                out.println("<tr>");
                out.println("<td>" + i + "</td>");
                out.println("<td>" + rsStaff.getInt("staff_id") + "</td>");
                out.println("<td>" + rsStaff.getInt("user_id") + "</td>");
                out.println("<td>" + rsStaff.getString("user_name") + "</td>");
                out.println("<td>" + rsStaff.getString("address") + "</td>");
                out.println("<td>" + rsStaff.getString("phone_no") + "</td>");
                out.println("<td>" + rsStaff.getString("dob") + "</td>");
                out.println("<td>" + rsStaff.getString("aadhar") + "</td>");
                out.println("<td><a href='staffEdit?sid=" + rsStaff.getInt("staff_id") + "'>Edit</a></td>");
                out.println("<td><a href='staffDelete?sid=" + rsStaff.getInt("staff_id") + "'>Delete</a></td>");
                out.println("</tr>");
                i++;
            }
            
            out.println("</table>");
            out.println("</body></html>");
            out.close();

            if (rsStaff != null) rsStaff.close();
            if (pstStaff != null) pstStaff.close();

        } catch (IOException | SQLException | ClassNotFoundException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}