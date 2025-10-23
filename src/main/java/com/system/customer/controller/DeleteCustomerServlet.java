package com.system.customer.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.system.constants.AppConstants;
import com.system.customer.dao.CustomerDAO;
import com.system.customer.model.Customer;

@WebServlet("/DeleteCustomerServlet")
public class DeleteCustomerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id = request.getParameter("userID");
	
		boolean isTrue = CustomerDAO.deleteCustomer(id);
		
		if (isTrue == true) {
			RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegFailure_Redirect);
			dis.forward(request, response);
		}
		
		else {
			List <Customer> custDetails = CustomerDAO.getCustomer(id);
			request.setAttribute("cusDetails", custDetails);
			RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegSuccess_Redirect);
			dis.forward(request, response);
		}
	}

}
