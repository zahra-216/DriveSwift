package com.system.myBookings.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.PreparedStatement;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.system.dbconnect.DBConnect;
import com.system.myBookings.model.Bookings;

public class MybookingDbUtil {
	
	private static Connection con = null;
	private static PreparedStatement pstmt = null;
	private static ResultSet rs = null;
	
	// booking date from DB 
	public static List<Bookings> getBookingDetails(int userId){
		
		ArrayList<Bookings> bookings = new ArrayList<>();
		
		try {
			con = DBConnect.getConnection();
			String sql = "select * from bookings where user_id = ? ";
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, userId);
			rs = pstmt.executeQuery();
			
			while(rs.next()) {
				int user_id = rs.getInt(2);
				int booking_id = rs.getInt(1);
				int vehicle_id = rs.getInt(3);
				Date booking_date = rs.getDate(4);
				Date rental_start_date = rs.getDate(5);
				Date rental_end_date = rs.getDate(6);
				
				Bookings b = new Bookings(user_id, booking_id, vehicle_id, booking_date, rental_start_date, rental_end_date);
				bookings.add(b);
				
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		return bookings;
	}
	

//Create
	private static void insertCancelledBooking(Connection con, int bookingId, int userId, int vehicleId, Date bookingDate, Date rentalStartDate, Date rentalEndDate, String cancellationReason, Timestamp cancelledDate, int cancelledById, String cancelledByType) throws SQLException {
	    String insertSql = "INSERT INTO cancelled_booking (booking_id, user_id, vehicle_id, booking_date, rental_start_date, rental_end_date, cancellation_reason, cancelled_date, cancelled_by_id, cancelled_by_type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 'user')";
	    PreparedStatement pstmtInsert = con.prepareStatement(insertSql);
	    pstmtInsert.setInt(1, bookingId);
	    pstmtInsert.setInt(2, userId);
	    pstmtInsert.setInt(3, vehicleId);
	    pstmtInsert.setDate(4, bookingDate);
	    pstmtInsert.setDate(5, rentalStartDate);
	    pstmtInsert.setDate(6, rentalEndDate);
	    pstmtInsert.setString(7, cancellationReason);
	    pstmtInsert.setTimestamp(8, cancelledDate);
	    pstmtInsert.setInt(9, cancelledById);
	    pstmtInsert.setString(10, cancelledByType);
	    pstmtInsert.executeUpdate();
	    pstmtInsert.close();
	    System.out.println("Booking details successfully inserted into cancelled_booking table.");
	}
	

//Destroy
	private static void deleteBooking(Connection con, int bookingIdToCancel) throws SQLException {
        String deleteSql = "DELETE FROM booking WHERE booking_id = ?";
        PreparedStatement pstmtDelete = con.prepareStatement(deleteSql);
        pstmtDelete.setInt(1, bookingIdToCancel);
        pstmtDelete.executeUpdate();
        pstmtDelete.close();
        System.out.println("Booking successfully deleted.");
    }
	
	
	public static void cancelBooking(int bookingIdToCancel, String cancellationReason, int cancelledById, String cancelledByType) throws SQLException {
        Connection con = null;
        PreparedStatement pstmtSelect = null;
        ResultSet rs = null;

        try {
            con = DBConnect.getConnection();
            // Start a transaction.
            con.setAutoCommit(false);

            //Select the booking details from the booking table
            String selectSql = "SELECT booking_id, pickup_date, return_date, user_id, vehicle_id, booking_date as bookDate, rental_start_date, rental_end_date FROM booking WHERE booking_id = ?";
            pstmtSelect = con.prepareStatement(selectSql);
            pstmtSelect.setInt(1, bookingIdToCancel);
            rs = pstmtSelect.executeQuery();

            //Insert the booking details into the cancelled_booking table
            if (rs.next()) {
                int bookingId = rs.getInt("booking_id");
                Date rentalStartDate = rs.getDate("rental_start_date");
                Date rentalEndDate = rs.getDate("rental_end_date");
                int userId = rs.getInt("user_id");
                int vehicleId = rs.getInt("vehicle_id");
                Date bookingDate = rs.getDate("bookDate");
                Timestamp cancelledDate = new Timestamp(System.currentTimeMillis());

                insertCancelledBooking(con, bookingId, userId, vehicleId, bookingDate, rentalStartDate, rentalEndDate, cancellationReason, cancelledDate, cancelledById, cancelledByType);

                //Delete the booking from the booking table.
                deleteBooking(con, bookingIdToCancel);

                // Commit the transaction.
                con.commit();
                System.out.println("Transaction committed successfully.");
            } else {
                System.out.println("Booking not found with ID: " + bookingIdToCancel + ".  No action taken.");
            }

        } catch (SQLException e) {
            // Rollback the transaction if any error occurs.
            if (con != null) {
                try {
                    con.rollback();
                    System.err.println("Transaction rolled back.");
                } catch (SQLException ex) {
                    System.err.println("Error rolling back transaction: " + ex.getMessage());
                    e.printStackTrace();
                }
            }
            throw e; 

        } finally {
            try {
                if (rs != null) rs.close();
            } catch (SQLException e) {
                System.err.println("Error closing ResultSet: " + e.getMessage());
                e.printStackTrace();
            }
            try {
                if (pstmtSelect != null) pstmtSelect.close();
            } catch (SQLException e) {
                System.err.println("Error closing PreparedStatement (select): " + e.getMessage());
                e.printStackTrace();
            }
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                System.err.println("Error closing Connection: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
	
//Update
	public static boolean updateBookingDates(String bookingId, String rentalStart, String rentalEnd) throws SQLException {
        Connection con = null;
        PreparedStatement pstmt = null;
        boolean success = false;

        try {
            con = DBConnect.getConnection(); 
            String sql = "UPDATE bookings SET rental_start_date = ?, rental_end_date = ? WHERE booking_id = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, rentalStart);
            pstmt.setString(2, rentalEnd);
            pstmt.setString(3, bookingId);

            int rows = pstmt.executeUpdate();
            success = (rows > 0);
        } finally {
            if (pstmt != null) pstmt.close();
            if (con != null) con.close();
        }

        return success;
    }
	
	//Fetching rental start date
	public static Date getRentalStartDate(int bookingId) {
	    Connection con = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;
	    Date rentalStartDate = null;

	    try {
	        con = DBConnect.getConnection();
	        String sql = "SELECT rental_start_date FROM booking WHERE booking_id = ?";
	        pstmt = con.prepareStatement(sql);
	        pstmt.setInt(1, bookingId);
	        rs = pstmt.executeQuery();

	        if (rs.next()) {
	            rentalStartDate = rs.getDate("rental_start_date");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (pstmt != null) pstmt.close();
	            if (con != null) con.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return rentalStartDate;
	}


}








