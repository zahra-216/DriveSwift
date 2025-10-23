package com.system.vehicle.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.system.vehicle.model.Vehicle;


public class VehicleDAO implements VehicleDAOInterface{
	
	// Step 1: Create an instance of the Class type itself
			private static VehicleDAO instance;
			
			// Step 2: Make the constructor private
			private VehicleDAO() {} 
			
			// Step 3: Public method to provide access to the instance
			public static VehicleDAO getInstance() {
				if (instance == null) {
					synchronized (VehicleDAO.class) { // thread-safe initialization 
						if (instance == null) {
							instance = new VehicleDAO();
						}
					}
				}
				return instance;
			}
	
	 @Override
	 public List<Vehicle> getVehicle() {
		 List<Vehicle> vehicleList = new ArrayList<>();
	 
	        final String url = "jdbc:mysql://localhost:3306/driveswift_db";
	    	final String user = "root";
	    	final String pwd = "123456";
	    	
	    	Connection con = null;
	        Statement stmt = null;
	        ResultSet rs = null;
	    	
	    	try {
	    		Class.forName("com.mysql.jdbc.Driver");
	    		
	    		con = DriverManager.getConnection(url, user, pwd);
	    		stmt = con.createStatement();
	    		
	    		String sql = "select vehicle_id, vehicle_name, image_path, category, cost_per_km, availability_status, capacity, `range` from vehicle";
	    		rs = stmt.executeQuery(sql);
	    		
	    		while (rs.next()) {
	                int id = rs.getInt("vehicle_id");
	                String vehicleName = rs.getString("vehicle_name");
	                String imagePath = rs.getString("image_path");
	                String category = rs.getString("category"); 
	                double costPerKm = rs.getDouble("cost_per_km");
	                String availabilityStatus = rs.getString("availability_status");
	                int capacity = rs.getInt("capacity");
	                String range = rs.getString("range");
	                
	                //Check for null values.
	                if(vehicleName == null || imagePath == null || category == null || availabilityStatus == null || range == null){
	                   System.out.println("Null value encountered for one or more vehicle attributes. Skipping");
	                   continue;
	                }
	               
	                Vehicle vehicle = new Vehicle(id, vehicleName, imagePath, category, costPerKm, availabilityStatus, capacity, range);
	                vehicleList.add(vehicle);
	            }
	
	    	} catch (SQLException | ClassNotFoundException e) {
	    		e.printStackTrace();
	    	} finally {
	    		try {
	                if (rs != null) rs.close();
	                if (stmt != null) stmt.close();
	                if (con != null) con.close(); 
	            } catch (SQLException e) {
	                e.printStackTrace();
	            }
	    		
	    	}
	    	
			return vehicleList;
	 }
	 
}