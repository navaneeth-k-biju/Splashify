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
@WebServlet("/userDelete")
public class UserDelete extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            int userId = Integer.parseInt(request.getParameter("uid"));
            PreparedStatement pst = con.prepareStatement("delete from login where user_id=?");
            pst.setInt(1, userId);
            pst.executeUpdate();
            con.close();

            response.sendRedirect("userAdd");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
