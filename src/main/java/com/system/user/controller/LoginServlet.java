package com.system.user.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.system.admin.dao.AdminDBUtil;
import com.system.admin.dao.UpdatePassword;
import com.system.admin.model.Admin;
import com.system.constants.AppConstants;
import com.system.customer.dao.CustomerDAO;
import com.system.customer.dao.CustomerDAOInterface;
import com.system.admin.dao.AdminDAOInterface;
import com.system.customer.model.Customer;
import com.system.util.LoginUtil;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        PrintWriter out = response.getWriter();
    	
        String email = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");
        String action = request.getParameter("action");
        
        if (!LoginUtil.areCredentialsProvided(email, password)) {
			out.println("<script type = 'text/javascript'>");
            out.println("alert('Please enter both email and password.');");
            out.println("location = 'customerLogin.jsp' ");
            out.println("</script>");
            return;
        }

        HttpSession session = request.getSession();
        response.setContentType("text/html");

        // Handle password change request
        if ("changePassword".equals(action)) {
            String newPassword = request.getParameter("newpassword");
            boolean isUpdated = false;

            if ("admin".equalsIgnoreCase(role)) {
                isUpdated = UpdatePassword.updatePassword("admins", email, password, newPassword);
            } else if ("customer".equalsIgnoreCase(role)) {
                isUpdated = UpdatePassword.updatePassword("users", email, password, newPassword);
            }

            out.println("<script type=\"text/javascript\">");
            if (isUpdated) {
                out.println("alert('Password updated successfully!');");
                out.println("window.location.href = 'login.jsp';");
            } else {
                out.println("alert('Failed to update password. Please check your details.');");
                out.println("window.location.href = 'changeuserorpass.jsp';");
            }
            out.println("</script>");
            out.close();
            return;
        }

        // Normal login flow
        if ("admin".equalsIgnoreCase(role)) {
            try {
            	AdminDAOInterface DAO = AdminDBUtil.getInstance();
            	List<Admin> adminDetails = DAO.validate(email, password);
                

                if (adminDetails != null && !adminDetails.isEmpty()) {
                    Admin admin = adminDetails.get(0);
                    session.setAttribute("user", admin);
                    session.setAttribute("role", admin.getRole());
                    session.setAttribute("adminId", admin.getId());
                    response.sendRedirect("AdminHomeServlet?target=adminhome");
                } else {
                    out.println("<script>alert('Invalid admin credentials'); location='login.jsp';</script>");
                }

            } catch (Exception e) {
                e.printStackTrace();
                out.println("<script>alert('Server error occurred'); location='login.jsp';</script>");
            }
        }

        else if ("customer".equalsIgnoreCase(role)) {
            CustomerDAOInterface DAO = CustomerDAO.getInstance();
            boolean isValid = DAO.validate(email, password);

            if (isValid) {
                List<Customer> cusDetails = CustomerDAO.getCustomer(email);
                if (!cusDetails.isEmpty()) {
                    int userId = cusDetails.get(0).getId();
                    session.setAttribute("userID", String.valueOf(userId)); //store the retrieved user id in the session
                    request.setAttribute("cusDetails", cusDetails);

                    RequestDispatcher dis = request.getRequestDispatcher(AppConstants.RegSuccess_Redirect);
                    dis.forward(request, response);
                    
                } else {
                	// handle the case where the validation is true but no customer details are found
                    out.println("<script type='text/javascript'>");
                    out.println("alert('"+ AppConstants.CusDet_Retrieval_Error_Msg +"');");
                    out.println("location='login.jsp';");
                    out.println("</script>");
                }
            } else {
                out.println("<script type='text/javascript'>"); //to print to the web browser
                out.println("alert('"+ AppConstants.Invalid_Login_Msg +"');");
                out.println("location='login.jsp';");
                out.println("</script>");
            }
        }

        else {
            out.println("<script>alert('Please select a valid role'); location='login.jsp';</script>");
        }
    }
}
