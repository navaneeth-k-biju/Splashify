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
@WebServlet("/flat")
public class FlatServlet  extends HttpServlet{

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
			pst = con.prepareStatement("select * from flat_details");
			rs = pst.executeQuery();
			
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			
			HttpSession session = request.getSession(false);
			String name = (String)session.getAttribute("user");
			
			
			out.println("<html><body>");			
			out.println("<h1>Welcome " + name + "</h1><br><br>");
		    out.println("<a href='flat'>Flat</a><br>");
		    out.println("<a href=''>Customer</a><br>");
		    out.println("<a href='logout'>Logout</a>");
		    
			out.println("<h1> Flat Details</h1><br>");
			out.println("<form name='flat' method='post' action='flatSave'>");
		    out.println("Flat Name : <input type='text' name='flat_name'/><br><br>");
		    out.println("Flat Address : <input type='text' name='flat_address'/><br><br>");
		    out.println("<input type='submit' value='save'/>");
		    out.println("</form><br>");
			
			out.println("<table border = '1'>");
			out.println("<tr>");
			out.println("<th>SLNO</th>");
			out.println("<th>FLAT NAME</th>");
			out.println("<th>FLAT ADDRESS</th>");
			out.println("<th>ACTION</th>");
			out.println("<th>ACTION</th>");
			out.println("</tr>");
			int i=1;
			while(rs.next()) {
			out.println("<tr>");
			out.println("<td>"+i+"</td>");
			out.println("<td>"+rs.getString(2)+"</td>");
			out.println("<td>"+rs.getString(3)+"</td>");
			out.println("<td><a href = 'flatEdit?fid="+rs.getInt(1)+"'>Edit</a></td>");
			out.println("<td><a href = 'flatDelete?fid="+rs.getInt(1)+"'>Delete</a></td>");
			
			out.println("</tr>");
			i++;
			}
			out.println("</table>");
			out.println("</body></html>");
			
		}catch(IOException | SQLException | ClassNotFoundException ex) {
			ex.printStackTrace();
		}
	}
}
