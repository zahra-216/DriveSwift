package com.system.admin.dao;
//database access objects

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import java.util.List;

import com.system.admin.model.Admin;

import com.system.dbconnect.DBConnect;

public class AdminDBUtil implements AdminDAOInterface{
	
	// Step 1: Create an instance of the Class type itself
	private static AdminDBUtil instance;
	
	// Step 2: Make the constructor private
	private AdminDBUtil() {}
	
	// Step 3: Public method to provide access to the instance
	public static AdminDBUtil getInstance() {
		if (instance == null) {
			synchronized (AdminDBUtil.class) { // thread-safe initialization 
				if (instance == null) {
					instance = new AdminDBUtil();
				}
			}
		}
		return instance;
	}
	
	
	@Override
	 public List<Admin> validate(String username, String password) throws SQLException { // Declare SQLException
	        ArrayList<Admin> admin = new ArrayList<>();
	        Connection con = null; // Declare Connection outside the try block
	        Statement stat = null;
	        ResultSet rs = null;

	        try {
	            //make connection
	            con = DBConnect.getConnection();
	            stat = con.createStatement();
	            String sql = "select * from admins where email='" + username + "' and password='" + password + "'";
	            rs = stat.executeQuery(sql);

	            //if matching
	            if (rs.next()) {
	                //get result set values
	                int id = rs.getInt(1);
	                String full_name = rs.getString(2);
	                String email = rs.getString(3);
	                String pswd = rs.getString(4);
	                String role = rs.getString(5);

	                Admin a = new Admin(id, full_name, email, pswd, role);

	                //return object in the array
	                admin.add(a);
	            }

	        }  finally {
	            // Close database resources in a finally block to ensure they are always closed
	            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
	            try { if (stat != null) stat.close(); } catch (SQLException e) { e.printStackTrace(); }
	            try { if (con != null) con.close(); } catch (SQLException e) { e.printStackTrace(); }
	        }
	        return admin;
	    }
	    
	    
	}