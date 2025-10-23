package com.system.cancelRental.controller;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.system.myBookings.dao.MybookingDbUtil;

@WebServlet("/EditDateServlet")
public class EditDateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
        
        String bookingId = request.getParameter("bookingId");
        String rentalStartDate = request.getParameter("rentalStartDate");
        String rentalEndDate = request.getParameter("rentalEndDate");

        boolean isUpdated = false;
        try {
            isUpdated = MybookingDbUtil.updateBookingDates(bookingId, rentalStartDate, rentalEndDate);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (isUpdated) {
            response.sendRedirect("MyBookings.jsp");
        } else {
            request.setAttribute("message", "Failed to update booking.");
            RequestDispatcher rd = request.getRequestDispatcher("editDate.jsp");
            rd.forward(request, response);
        }
    }
}
