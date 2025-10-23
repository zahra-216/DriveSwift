<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Delete Customer Profile</title>
	
	<link rel = "stylesheet" href = "css/deleteCustomer.css">
</head>

<body>
	<!-- catch the data that comes from the url of userAccount.jsp -->
	<%
		//this tag is used to write java code 
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String nic = request.getParameter("nic");
		String address = request.getParameter("address");
	%>
	
	<h2>Delete Customer Account</h2>
	
	<form action = "delete" method = "post">
	<table>
		<tr>
			<td>User ID</td>
			<td><input type = "text" name = "userID" value = "<%= id %>" readonly></td>
		</tr>
		
		<tr>
			<td>Name</td>
			<td><input type = "text" name = "name" value = "<%= name %>" readonly></td>
		</tr>
		
		<tr>
			<td>Email</td>
			<td><input type = "email" name = "email" value = "<%= email %>" readonly></td>
		</tr>
		
		<tr>
			<td>Phone</td>
			<td><input type = "tel" name = "phone" value = "<%= phone %>" readonly></td>
		</tr>
		
		<tr>
			<td>NIC</td>
			<td><input type = "text" name = "nic" value = "<%= nic %>" readonly></td>
		</tr>
		
		<tr>
			<td>Address</td>
			<td><input type = "text" name = "address" value = "<%= address %>" readonly></td>
		</tr>
		
	</table>
		
		<br>
		<input type = "submit" name = "btn" value = "Delete My Profile">
		
	</form>
	

</body>
</html>