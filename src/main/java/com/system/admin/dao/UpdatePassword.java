package com.system.admin.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.system.dbconnect.DBConnect;

public class UpdatePassword {

    // UPDATE PASSWORD
	public static boolean updatePassword(String tableName, String username, String currentPassword, String newPassword) {
	    boolean isUpdated = false;
	    Connection con = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    try {
	        con = DBConnect.getConnection();

	        // Validate user from correct table
	        String verifySql = "SELECT password FROM " + tableName + " WHERE email=?";
	        pstmt = con.prepareStatement(verifySql);
	        pstmt.setString(1, username);
	        rs = pstmt.executeQuery();

	        if (rs.next()) {
	            String storedPassword = rs.getString("password");
	            if (storedPassword.equals(currentPassword)) {
	                // Update the password
	                String updateSql = "UPDATE " + tableName + " SET password=? WHERE email=?";
	                pstmt = con.prepareStatement(updateSql);
	                pstmt.setString(1, newPassword);
	                pstmt.setString(2, username);
	                int rowsAffected = pstmt.executeUpdate();
	                isUpdated = rowsAffected > 0;
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try { if (rs != null) rs.close(); } catch (SQLException e) {}
	        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
	        try { if (con != null) con.close(); } catch (SQLException e) {}
	    }

	    return isUpdated;
	}

}
