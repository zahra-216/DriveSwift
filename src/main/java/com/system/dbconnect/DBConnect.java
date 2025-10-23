package com.system.dbconnect;

import com.system.util.PropertyUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
	
	private static volatile Connection con; //create a Connection variable. making it volatile for thread safety
	
	//private constructor to prevent external instantiation
	private DBConnect() {
		try {
			String driver = PropertyUtil.get("db.driver");
            String url = PropertyUtil.get("db.url");
            String user = PropertyUtil.get("db.username");
            String pwd = PropertyUtil.get("db.password");
            
			Class.forName(driver);	
			con = DriverManager.getConnection(url, user, pwd);
			
		} catch (ClassNotFoundException e) { 
			System.out.println("Error: MySQL JDBC driver not found");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("Error: Database connection failed");
			e.printStackTrace();
		}
	}
	
	//public static method to get the singleton instance
	public static Connection getConnection() {
		if (con == null) {
			synchronized (DBConnect.class) {
				if (con == null) {
					new DBConnect(); //instance is created only once
				}
			}
		}
		
		return con;
	}
	
	//method to close the connection
	public static void closeConnection() {
		if (con != null) {
			try {
				con.close();
				con = null;
				
			} catch (SQLException e) {
				System.out.println("Error: Failed to close the database connection");
				e.printStackTrace();
			}
		}
		
	}
	
} 
