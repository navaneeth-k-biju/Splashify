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

@WebServlet("/userAdd")
public class UserAdd extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

    Connection con = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    int i = 1;

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            
            pst = con.prepareStatement("select * from login where user_role = 'staff'");
            rs = pst.executeQuery();

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            HttpSession session = request.getSession(false);
            String name = (String) session.getAttribute("user");

            out.println("<html><body>");
            out.println("<h1>Welcome " + name + "</h1><br>");
            out.println("<h2>Add Staff</h2><br>");

            // Form
            out.println("<form name='user' method='post' action='userSave'>");
            out.println("Username : <input type='text' name='user_name' required/><br><br>");
            out.println("Password : <input type='password' name='user_password' required/><br><br>");
            out.println("Role : <select name='user_role'>");
            out.println("<option value='staff'>Staff</option>"); // ONLY STAFF SHOULD BE ADDED
            out.println("</select><br><br>");
            out.println("<input type='submit' value='Save User'/>");
            out.println("</form><br><hr>");

            // Table
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>SL No</th>");
            out.println("<th>User ID</th>");
            out.println("<th>Username</th>");
            out.println("<th>Password</th>");
            out.println("<th>Role</th>");
            out.println("<th>Edit</th>");
            out.println("<th>Delete</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + i + "</td>");
                out.println("<td>" + rs.getInt("user_id") + "</td>");
                out.println("<td>" + rs.getString("user_name") + "</td>");
                out.println("<td>" + rs.getString("user_password") + "</td>");
                out.println("<td>" + rs.getString("user_role") + "</td>");
                out.println("<td><a href='userEdit?uid=" + rs.getInt("user_id") + "'>Edit</a></td>");
                out.println("<td><a href='userDelete?uid=" + rs.getInt("user_id") + "'>Delete</a></td>");
                out.println("</tr>");
                i++;
            }

            out.println("</table>");
            out.println("</body></html>");
            out.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

