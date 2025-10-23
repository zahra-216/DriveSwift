<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
	<%@ page import="com.system.customer.dao.CustomerDAO" %>
	<%@ page import="com.system.customer.model.Customer" %>
	<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer Profile</title>

<link rel = "stylesheet" href = "css/customerProfile.css">
</head>

<body>
	<!-- include the header.jsp file -->
	<jsp:include page = "header.jsp"/>
	
	<%
		String userName = null;
		Integer userID = null;
	
		HttpSession userSession = request.getSession(false);
		if (userSession == null || request.getAttribute("cusDetails") == null) {
			response.sendRedirect("login.jsp");
			return; //stop further processing
		} 
		
		else {
			List<Customer> customerList = (List<Customer>) request.getAttribute("cusDetails");
			if (!customerList.isEmpty()) {
				Customer loggedInUser = customerList.get(0);
				userID = loggedInUser.getId();
				userName = loggedInUser.getName();
			}
			
			else {
				//handle the case where cusDetails is empty
				response.sendRedirect("login.jsp");
				return;
			}
			
		}
	%>
	
	<div class = "profile_content">
		<h1 class = "welcomeMsg">Welcome, <%= userName %>!</h1>
		
			<section class = "details_container">
			<h2 class = "user_header">User Details</h2>
			<table class = "userTable">
			
			<thead>
				<tr>
					<th>Field</th>
					<th>Value</th>
				</tr>
			</thead>
			
			<tbody>
				<c:forEach var = "cus" items = "${cusDetails}">
				<!-- item name is the name that we set in the request.setAttribute method in the LoginServelet page --> 
					
				<!-- assign the user data to variables  -->
				<c:set var = "id" value = "${cus.id}"/>
				<c:set var = "name" value = "${cus.name}"/>
				<c:set var = "email" value = "${cus.email}"/>
				<c:set var = "password" value = "${cus.password}"/>
				<c:set var = "phone" value = "${cus.phone}"/>
				<c:set var = "nic" value = "${cus.nic}"/>
				<c:set var = "address" value = "${cus.address}"/>
				
					<tr>
						<td>Customer ID</td>
						<td>${cus.id}</td>
					</tr>	
					<tr>
						<td>Name</td>
						<td>${cus.name}</td>
					</tr>	
					<tr>
						<td>Email</td>
						<td>${cus.email}</td>
					</tr>
					<tr>
						<td>Password</td>
						<td>${cus.password}</td>
					</tr>
					<tr>
						<td>Phone</td>
						<td>${cus.phone}</td>
					</tr>
					<tr>
						<td>NIC</td>
						<td>${cus.nic}</td>
					</tr>
					<tr>
						<td>Address</td>
						<td>${cus.address}</td>
					</tr>
					
				</c:forEach>
				
			</tbody>
			</table>
			
			<div class = "button_container">
			
			<!-- create url to mention which page to transfer-->
			<c:url value = "updateCustomer.jsp" var = "cusUpdate">
				<!-- value is the variable name that we set in c:set -->
				<!-- c:param method to indicate what data to be passed to the transferring page -->
				<c:param name = "id" value = "${id}"/>
				<c:param name = "name" value = "${name}"/>
				<c:param name = "email" value = "${email}"/>
				<c:param name = "password" value = "${password}"/>
				<c:param name = "phone" value = "${phone}"/>
				<c:param name = "nic" value = "${nic}"/>
				<c:param name = "address" value = "${address}"/>
			</c:url>
			
			<!-- href is the variable name in c:url -->
			<a href = "${cusUpdate}" class = "button_link">
			<input type = "button" name = "update" value = "Edit My Profile">
			</a> <br><br>
			
			
			<c:url value = "deleteCustomer.jsp" var = "cusDelete">
				<!-- value is the variable name that we set in c:set -->
				<c:param name = "id" value = "${id}"/>
				<c:param name = "name" value = "${name}"/>
				<c:param name = "email" value = "${email}"/>
				<c:param name = "password" value = "${password}"/>
				<c:param name = "phone" value = "${phone}"/>
				<c:param name = "nic" value = "${nic}"/>
				<c:param name = "address" value = "${address}"/>
			</c:url>
			
			<a href = "${cusDelete}" class = "button_link">
			<input type = "button" name = "delete" value = "Delete My Profile">
			</a>
			
			<a href = "MyBookings.jsp" class = "button_link"><input type="button" value="View My Bookings"></a>
			
			<a href = "CustomerLogoutServlet" class = "button_link"><input type="button" value="Logout"></a>
			
			</div>
		</section>
	</div>
		
	<!-- include the header.jsp file -->
	<jsp:include page = "footer.jsp"/>
	
</body>
</html>