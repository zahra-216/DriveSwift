<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<link rel = "stylesheet" href = "css/registerCustomer.css">

</head>

<body>
	<div class = "container">
	<h1 class = "label">Register</h1>
	
		<form action = "register" method = "post" class = "register-form">
			<div class = "input-name">Name</div>
			<input type = "text" name = "name" placeholder = "Enter your full name" required> <br>
			
			<div class = "input-name">Email</div>
			<input type = "email" name = "email" placeholder = "Enter your email"
				   pattern="^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$"
				   title = "Email can only have the following special characters . _ % + - and must end with @gmail.com, @mail.com, or @email.com." required> <br>
			
			<div class = "form_row">
				<div class = "form_col">
					<div class = "input-name">Password</div>
					<input type = "password" name = "pwd" id = "pwd" placeholder = "Enter a password" required> <br>
				</div>
			
				<div class = "form_col">
					<div class = "input-name">Confirm Password</div>
					<input type = "password" name = "cfrPwd" id = "cnfrpwd" placeholder = "Re-enter password" required> <br>
				</div>
			</div>
				
			<div class = "form_row">
				<div class = "form_col">
					<div class = "input-name">Phone</div>
					<input type = "tel" name = "phone" placeholder = "Enter your phone number" required> <br>	
						<% String error = (String) request.getAttribute("errorMessage"); %>
						<% if (error != null) { %>
	    				<p id="phoneError" style ="color: red; font-size: 13px; margin-top:2px;"><%= error %></p>
						<% } %>
				</div>
				
				<div class = "form_col">
					<div class = "input-name">NIC</div>
					<input type = "text" name = "nic" placeholder = "Enter your NIC number" required> <br>
						<% String errorNIC = (String) request.getAttribute("errorNIC"); %>
						<% if (errorNIC != null) { %>
	    				<p id="NICError" style ="color: red; font-size: 13px; margin-top:2px;"><%= errorNIC %></p>
						<% } %>
				</div>
			</div>
			
			<div class = "input-name">Address</div>
			<input type = "text" name = "address" placeholder = "Enter your address" required> <br>
			
			<div class = "checkBox">
	    		<input type="checkbox" class="inputStyle" id="checkBox" onclick="enableButton()">
	    		<label for = "checkBox">Accept Terms and Conditions</label>
			</div> <br>
			
			<input type = "submit" name = "btn" value = "Sign-Up" class = "btn" id = "registerBtn" onclick = "return checkPassword()" disabled>
			
			<p class = "login">Already have an account?<a href = "login.jsp"> Login</a></p>
		</form>
	</div>
	
	<script src = "js/register.js"></script> 
	
</body>
</html>