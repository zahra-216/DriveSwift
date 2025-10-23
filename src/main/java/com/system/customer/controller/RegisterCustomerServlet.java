package com.system.customer.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.system.constants.AppConstants;
import com.system.customer.dao.CustomerDAO;
import com.system.customer.exception.InvalidPhoneNumberDigits;
import com.system.customer.exception.InvalidPhoneNumberStart;
import com.system.util.ValidationUtil;
import com.system.customer.exception.InvalidNIC;

@WebServlet("/RegisterCustomerServlet")
public class RegisterCustomerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//create variables to catch data from the jsp page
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
			
			//continue if phone and NIC is valid
			boolean isTrue = CustomerDAO.insertCustomer(name, email, password, phone, nic, address);
			
			if (isTrue == true) {
				RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegSuccess_Redirect);
				dis.forward(request, response);
			}
			
			else {
				RequestDispatcher dis2 = request.getRequestDispatcher(AppConstants.RegFailure_Redirect);
				dis2.forward(request, response);
			}
			
		} catch (InvalidPhoneNumberDigits | InvalidPhoneNumberStart e) {
			//send custom error message to registerCustomer.jsp
			request.setAttribute("errorMessage", e.getMessage());
            RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegFailure_Redirect);
            dis.forward(request, response);
            
		} catch (InvalidNIC exc) {
			//send custom error message to registerCustomer.jsp
			request.setAttribute("errorNIC", exc.getMessage());
            RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegFailure_Redirect);
            dis.forward(request, response);
		}
							
	}

}
