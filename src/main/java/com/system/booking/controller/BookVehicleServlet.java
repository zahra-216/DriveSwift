package com.system.booking.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.system.booking.dao.BookingDAO;

@WebServlet("/BookVehicleServlet")
public class BookVehicleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//create variables to catch data from booking form
		String userID = request.getParameter("userID");
		String vehicleID = request.getParameter("vehicleID");
		String bDate = request.getParameter("bDate");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		
		boolean isTrue = BookingDAO.insertBooking(userID, vehicleID, bDate, startDate, endDate);
		
		if (isTrue == true) {
			//booking successful : show alert and redirect to home
			response.setContentType("text/html");
			response.getWriter().println("<script type = 'text/javascript'>");
			response.getWriter().println("alert('Booking successful!');");
			response.getWriter().println("window.location.href = 'customerHome.jsp';");
			response.getWriter().println("</script>");
		}
		 
		else {
			//booking failed : show alert and redirect back to booking.jsp
			response.setContentType("text/html");
			response.getWriter().println("<script type = 'text/javascript'>");
			response.getWriter().println("alert('Booking failed. Please try again!');");
			response.getWriter().println("window.location.href = 'booking.jsp';");
			response.getWriter().println("</script>");
		}
	}

}
