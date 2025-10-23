//package com.system.customer.controller;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.List;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//import com.system.constants.AppConstants;
//import com.system.customer.dao.CustomerDAO;
//import com.system.customer.dao.CustomerDAOInterface;
//import com.system.customer.model.Customer;
//import com.system.util.LoginUtil;
//
//@WebServlet("/CustomerLoginServlet")
//public class CustomerLoginServlet extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		
//		//to show java script error
//		PrintWriter out = response.getWriter();
//		response.setContentType("text/html");
//		
//		//pass the parameters(un, pwd) from the login jsp page to login controller page
//		//uname and pass are the names given for the inputs in the jsp file
//		String userName = request.getParameter("uname");
//		String password = request.getParameter("pass");
//		boolean isTrue;
//		
//		if (!LoginUtil.areCredentialsProvided(userName, password)) {
//            out.println("<script type = 'text/javascript'>");
//            out.println("alert('Please enter both email and password.');");
//            out.println("location = 'customerLogin.jsp' ");
//            out.println("</script>");
//            return;
//        }
//		
//		CustomerDAOInterface DAO = CustomerDAO.getInstance();
//		isTrue = DAO.validate(userName, password);
//		
//		if (isTrue == true) {
//			HttpSession session = request.getSession(); //get session
//			List<Customer> cusDetails = CustomerDAO.getCustomer(userName);
//			
//			if (!cusDetails.isEmpty()) {
//				int userId = cusDetails.get(0).getId();
//				session.setAttribute("userID", String.valueOf(userId)); //store the retrieved user id in the session
//				request.setAttribute("cusDetails", cusDetails);
//				
//				RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegSuccess_Redirect);
//				dis.forward(request, response);
//			}
//			
//			else {
//				// handle the case where the validation is true but no customer details are found
//				out.println("<script type = 'text/javascript'>");
//				out.println("alert('"+ AppConstants.CusDet_Retrieval_Error_Msg +"');");
//				out.println("location = 'customerLogin.jsp' ");
//				out.println("</script>");
//			}
//		}
//		
//		else {
//			out.println("<script type = 'text/javascript'>"); //to print to the web browser
//			out.println("alert('"+ AppConstants.Invalid_Login_Msg +"');");
//			out.println("location = 'customerLogin.jsp' ");
//			out.println("</script>");
//		}	
//	}
//}
