package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/admin")
public class AdminHome extends HttpServlet {

	private static final long serialVersionUID = 1L;
	public void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException {
		//forward the request to dopost()
		doPost(request ,response);
	}
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException,ServletException {
		
		try {
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			
			HttpSession session = request.getSession(false);
			String name = (String)session.getAttribute("user");
			
			
			out.println("<html><body>");
			out.println("<h1>Welcome " + name + "</h1><br><br>");

			out.println("<div style='display:flex; gap:20px; flex-wrap:wrap;'>");
			out.println("<a href='userAdd'>Add staff</a>");
			out.println("<a href='staffAdd'>Staff Details</a>");
			out.println("<a href='staffSalary'>Staff Salary Details</a>");
			out.println("<a href='flat'>Flat Details</a>");
			out.println("<a href='customerAdd'>Customer Details</a>");
			out.println("<a href='vehicleAdd'>Vehicle Details</a>");
			out.println("<a href='carWashDetails'>Car Wash Details</a>");
			out.println("<a href='carWashStaffDetails'>Car Wash Staff Details</a>");
			out.println("<a href='paymentDetails'>Payment Details</a>");
			out.println("<a href='logout'>Logout</a>");
			out.println("</div>");

			out.println("</body></html>");

			
			out.close();
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	
	
}
