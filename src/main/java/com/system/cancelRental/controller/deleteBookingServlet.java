package com.system.cancelRental.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.system.dbconnect.DBConnect;

@WebServlet("/deleteBookingServlet")
public class deleteBookingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // Get booking ID passed as attribute from InsertReasonForm
            int bookingIdToDelete = (int) request.getAttribute("bookingId");

            conn = DBConnect.getConnection();

            String sql = "DELETE FROM booking WHERE booking_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, bookingIdToDelete);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                request.setAttribute("message", "Booking deleted successfully.");
            } else {
                request.setAttribute("message", "Booking not found.");
            }

            RequestDispatcher dispatcher = request.getRequestDispatcher("confirmation.jsp");
            dispatcher.forward(request, response);

        } catch (SQLException e) {
            request.setAttribute("message", "Error deleting booking: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
