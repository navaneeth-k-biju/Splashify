package com.carwash;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/customerDelete")
public class CustomerDeleteServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "Navaneeth@2003";
	   
	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;
	
	public void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException {
		try {
			
			
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL,USER,PASSWORD);
			
			String id = request.getParameter("cid");
			int cid = Integer.parseInt(id);
					
			pst = con.prepareStatement("delete from customer_details where customer_id = ?");
			pst.setInt(1,cid);
			int flag = pst.executeUpdate();
			
			if(flag>0)
				response.sendRedirect("customerAdd");
			else
				response.sendRedirect("admin");
		}catch(Exception ex) {
			ex.printStackTrace();
		
		}
		
		   
	   }
	
}
