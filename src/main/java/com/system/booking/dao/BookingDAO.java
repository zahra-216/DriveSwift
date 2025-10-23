package com.system.booking.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.system.dbconnect.DBConnect;

public class BookingDAO {
	
	private static boolean isSuccess; //create a boolean variable called isSuccess
	private static Connection con = null; //create a Connection variable
	private static Statement stmt = null; //create a Statement variable
	
	public static boolean insertBooking(String userID, String vehicleID, String bDate, String startDate, String endDate) {
		isSuccess = false;
		
		//int conBDate = Integer.parseInt(bDate);
		//int conStartDate = Integer.parseInt(startDate);
		//int conEndDate = Integer.parseInt(endDate);
		
		try {
			//get DB connection
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "insert into bookings values (0, '"+userID+"', '"+vehicleID+"', '"+bDate+"', '"+startDate+"', '"+endDate+"')";
			int rowsAffected = stmt.executeUpdate(sql);
			
			if (rowsAffected > 0) {
				isSuccess = true; 
			}
			
			else {
				isSuccess = false;
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			closeStatement(stmt);
		}
		
		return isSuccess;
	}
	
	private static void closeStatement(Statement stmt) {
		try {
			if (stmt != null) stmt.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
