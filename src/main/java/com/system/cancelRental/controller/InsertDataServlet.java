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


@WebServlet("/InsertDataServlet")
public class InsertDataServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // Get parameters
            int bookingId = Integer.parseInt(request.getParameter("bookingId"));
            String cancellationReason = request.getParameter("cancellationReason");

            // Get database connection
            conn = DBConnect.getConnection();
            conn.setAutoCommit(false);

            //Execute the SQL statement.
            String sql = "INSERT INTO cancelled_booking (booking_id, cancellation_reason) VALUES (?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, bookingId);
            pstmt.setString(2, cancellationReason);
            pstmt.executeUpdate();

            // Call the DeleteBookingServlet using RequestDispatcher
            RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/deleteBookingServlet");
            dispatcher.forward(request, response);

            conn.commit();

        } catch (SQLException e) {
            //Handle errors
        	if (conn != null) {
                try {
                    conn.rollback(); // Rollback on error
                } catch (SQLException ex) {
                    ex.printStackTrace(); // Log rollback error
                }
            }
            request.setAttribute("message", "Error cancelling booking: " + e.getMessage());
            e.printStackTrace();

        } finally {
            try {
                if (pstmt != null) pstmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
