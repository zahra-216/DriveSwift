package com.system.cancelRental.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.system.myBookings.dao.MybookingDbUtil;
import com.system.myBookings.model.Bookings;

@WebServlet("/MyBookingsServlet")
public class myBookingsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Get the user ID
        HttpSession session = request.getSession(false); // Don't create a new session if one doesn't exist
        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect("userProfile.jsp");
            return;
        }
        int userId = (Integer) session.getAttribute("user_id");

        // 2. Fetch bookings
        List<Bookings> bookingsList = MybookingDbUtil.getBookingDetails(userId);

        // 3. Set the attribute
        request.setAttribute("Bookings", bookingsList);

        // 4. Forward to JSP
        request.getRequestDispatcher("MyBookings.jsp").forward(request, response);
    }
}