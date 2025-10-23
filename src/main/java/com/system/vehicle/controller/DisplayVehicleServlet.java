package com.system.vehicle.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.system.constants.AppConstants;
import com.system.vehicle.dao.VehicleDAO;
import com.system.vehicle.dao.VehicleDAOInterface;
import com.system.vehicle.model.Vehicle;

//@WebServlet("/DisplayVehicleServlet")
public class DisplayVehicleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String path = request.getServletPath();
		VehicleDAOInterface DAO = 	VehicleDAO.getInstance();
		
		if ("/vehicle".equals(path)) {
			// get all vehicle details
			List<Vehicle> vehicleList = DAO.getVehicle();
			request.setAttribute("vehicleList", vehicleList);
			
			RequestDispatcher dis = request.getRequestDispatcher(AppConstants.Vehicles);
			dis.forward(request, response);  
		}
		
		else {
			// handle other requests (if any) or send an error
            response.sendError(HttpServletResponse.SC_NOT_FOUND); // 404 Not Found
		}
		
	}

}
