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
import com.system.util.ValidationUtil;
import com.system.customer.exception.InvalidPhoneNumberDigits;
import com.system.customer.exception.InvalidPhoneNumberStart;
import com.system.customer.exception.InvalidNIC;

@WebServlet("/UpdateCustomerServlet")
public class UpdateCustomerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String id = request.getParameter("userID");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("pwd");
		String phone = request.getParameter("phone");
		String nic = request.getParameter("nic");
		String address = request.getParameter("address");
		
		try {
			ValidationUtil.validateEmail(email);
            ValidationUtil.validatePhoneNumber(phone);
            ValidationUtil.validateNIC(nic);
            
    		boolean isTrue = CustomerDAO.updateCustomer(id, name, email, password, phone, nic, address);
    		
    		if (isTrue == true) {
    			List <Customer> custDetails = CustomerDAO.getCustomer(email);
    			request.setAttribute("cusDetails", custDetails);
    			
    			RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegSuccess_Redirect);
    			dis.forward(request, response);
    		}
    		
    		else {
    			List <Customer> custDetails = CustomerDAO.getCustomer(email);
    			request.setAttribute("cusDetails", custDetails);
    			
    			RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegSuccess_Redirect);
    			dis.forward(request, response);
    		}
            
		} catch (InvalidPhoneNumberDigits | InvalidPhoneNumberStart e) {
			//send custom error message
			request.setAttribute("errorMessage", e.getMessage());
            RequestDispatcher dis = request.getRequestDispatcher(AppConstants.CusUpdate);
            dis.forward(request, response);
            
		} catch (InvalidNIC e) {
			//send custom error message 
			request.setAttribute("errorNIC", e.getMessage());
            RequestDispatcher dis = request.getRequestDispatcher(AppConstants.CusUpdate);
            dis.forward(request, response);
		}
	}

}
