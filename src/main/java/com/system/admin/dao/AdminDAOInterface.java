package com.system.admin.dao;

import java.sql.SQLException;
import java.util.List;

import com.system.admin.model.Admin;

public interface AdminDAOInterface {
	
	public List<Admin> validate(String username, String password) throws SQLException;
	
	

}
