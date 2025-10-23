package com.system.customer.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.system.customer.model.Customer;
import com.system.dbconnect.DBConnect;

public class CustomerDAO implements CustomerDAOInterface{
	private static boolean isSuccess; //create a boolean variable called isSuccess
	private static Statement stmt = null; //create a Statement variable
	private static ResultSet rs = null; //create a ResultSet variable
	
	// Step 1: Create an instance of the Class type itself
	private static CustomerDAO instance;
	
	// Step 2: Make the constructor private
	private CustomerDAO() {}
	
	// Step 3: Public method to provide access to the instance
	public static CustomerDAO getInstance() {
		if (instance == null) {
			synchronized (CustomerDAO.class) { // thread-safe initialization 
				if (instance == null) {
					instance = new CustomerDAO();
				}
			}
		}
		return instance;
	}
	
	@Override
	public boolean validate(String username, String password) {
		Connection con = null; //create a Connection variable
		
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "select * from users where email = '"+username+"' and password = '"+password+"' ";
			rs = stmt.executeQuery(sql);
			
			if (rs.next()) {
				//rs.next() method returns true (boolean value) if the user name and password matches the existing values in the table
				isSuccess = true;
			}
			
			else {
				isSuccess = false;
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			closeResources();
		}
		
		return isSuccess;
	}
	
	@Override
	//retrieve user name from the DB when the userID is given
	public String getUserNameById(int userID) {
		String name = null; //create String variable to store the name
		Connection con = null; //create connection variable
		
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "select full_name from users where user_id = '"+userID+"' ";
			rs = stmt.executeQuery(sql);
			
			if (rs.next()) {
				name = rs.getString("full_name");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			closeResources();
		}
		return name;
	}
	
	//method to retrieve user details from the DB when user name is given 
	public static List<Customer> getCustomer(String userName) {
		ArrayList<Customer> customer = new ArrayList<>();
		Connection con = null; //create a Connection variable
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "select * from users where email = '"+userName+"' ";
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int id = rs.getInt("user_id");
				String name = rs.getString("full_name");
				String email = rs.getString("email");
				String password = rs.getString("password");
				String phone = rs.getString("phone");
				String nic = rs.getString("nic_number");
				String address = rs.getString("address");
				
				Customer cus = new Customer(id, name, email, password, phone, nic, address);
				customer.add(cus); 
			}
			
		} catch (SQLException e) { 
			e.printStackTrace();
		} finally {
			closeResources();
		}
		
		return customer;
	}

	//method to insert data into DB
	public static boolean insertCustomer(String name, String email, String password, String phone, String NIC, String address) {
		boolean isSuccess = false;
		Connection con = null; //create a Connection variable
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "insert into users values (0, '"+name+"', '"+email+"', '"+password+"', '"+phone+"', '"+NIC+"', '"+address+"')";
			int rowsAffected = stmt.executeUpdate(sql);
			//executeUpdate() method for insert statement 
			//executeUpdate() returns 2 values.
			//1 is returned if data has been inserted to table successfully and 0 is returned if not
		
			if (rowsAffected > 0) {
				isSuccess = true;
			}
			else {
				isSuccess = false;
			}
		
		} catch(SQLException e) {
			e.printStackTrace();
		} finally {
			closeStatement(stmt);
		}
		
		return isSuccess;
	}
	
	//method to update user data in DB
	public static boolean updateCustomer(String id, String name, String email, String password, String phone, String nic, String address) {
		Connection con = null; //create a Connection variable
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "update users set full_name = '"+name+"', email = '"+email+"', password = '"+password+"', phone = '"+phone+"', nic_number = '"+nic+"', address = '"+address+"' where user_id = '"+id+"' ";
			
			int rowsAffected = stmt.executeUpdate(sql);
			//executeUpdate() method for update statement 
			//executeUpdate() returns 2 values.
			//1 is returned if data has been inserted to table successfully and 0 is returned if not
			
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
	 
	
	//method to delete user data from DB 
	public static boolean deleteCustomer(String ID) {
		Connection con = null; //create a Connection variable
		int convertedID = Integer.parseInt(ID); //convert String id to integer id
		
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			
			String sql = "delete from users where user_id = '"+convertedID+"' ";
			int rowsAffected = stmt.executeUpdate(sql);
			//executeUpdate() method for delete statement 
			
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
	
	private static void closeResources() {
		try {
			if (rs != null) rs.close();
			if (stmt != null) stmt.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private static void closeStatement(Statement stmt) {
		try {
			if (stmt != null) stmt.close();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
}
