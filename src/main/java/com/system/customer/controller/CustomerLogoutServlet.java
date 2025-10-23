package com.system.customer.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.system.constants.AppConstants;

@WebServlet("/CustomerLogoutServlet")
public class CustomerLogoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//get session
		HttpSession session = request.getSession(false); // Use false to avoid creating a session if it doesn't exist
		if (session != null) {
			session.removeAttribute("userID");
			session.invalidate();
		}
		
		response.sendRedirect(AppConstants.CusLogin); //redirect to login page after logout
		
	}

}
