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
@WebServlet("/userSave")
public class UserSave extends HttpServlet {

	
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

            String username = request.getParameter("user_name");
            String password = request.getParameter("user_password");
            String role = request.getParameter("user_role");
            

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO login (user_name,user_password,user_role) VALUES (?, ?, ?)"
            );
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, role);
           

            int flag = pst.executeUpdate();

            if (flag > 0)
                response.sendRedirect("userAdd");
            else
                response.sendRedirect("admin");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	

}
