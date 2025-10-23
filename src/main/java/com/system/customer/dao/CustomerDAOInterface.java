package com.system.customer.dao;

public interface CustomerDAOInterface {
	
	//validate customer method
	boolean validate(String username, String password);
	
	//read customer name method
	String getUserNameById(int userID);
 
}
