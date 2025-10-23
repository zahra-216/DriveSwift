<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Edit Customer Profile</title>
	
	<link rel = "stylesheet" href = "css/updateCustomer.css">
</head>

<body>

	<!-- data passed across the url is visible in this method -->
	<!-- catch the data that comes from the url of userAccount.jsp -->
	<%
		//this tag is used to write java code inside a jsp page
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String pass = request.getParameter("password");
		String phone = request.getParameter("phone");
		String nic = request.getParameter("nic");
		String address = request.getParameter("address");
	%>
	
	<h2>Edit Customer Account</h2>

	<!-- action is the URL pattern given in the web.xml file -->
	<form action = "update" method = "post">
	<table>
		<tr>
			<td>User ID</td>
			<td><input type = "text" name = "userID" value = "<%= id %>" readonly> <br><br></td>
		</tr>
		
		<tr>
			<td>Name</td>
			<td><input type = "text" name = "name" value = "<%= name %>"> <br><br></td>
		</tr>
		
		<tr>
			<td>Email</td>
			<td><input type = "email" name = "email" value = "<%= email %>"> <br><br></td>
		</tr>
		
		<tr>
			<td>Password</td>
			<td><input type = "password" name = "pwd" value = "<%= pass %>"> <br><br></td>
		</tr>
		
		<tr>
			<td>Phone</td>
			<td><input type = "tel" name = "phone" value = "<%= phone %>"> <br><br></td>
		</tr>
		
		<tr>
			<td>NIC</td>
			<td><input type = "text" name = "nic" value = "<%= nic %>"> <br><br></td>
		</tr>
		
		<tr>
			<td>Address</td>
			<td><input type = "text" name = "address" value = "<%= address %>"> <br><br></td>
		</tr>
		
	</table>
		
		<br>
		<input type = "submit" name = "btn" value = "Edit My Profile">
		
	</form>

</body>
</html>