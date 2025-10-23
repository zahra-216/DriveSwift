<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet" type="text/css" href="css/login.css">
</head>
<body>

	<%--action should direct to a method to call the LoginServlet controller class via .xml file than just giving the servlet directly --%>
	<div class="login-container">
		<h1 class = "header-label">User Login</h1>
        <form action="LoginServlet" method="post" class = "login-form">
        	<div class = "input--name">
		    	<label for="role">Login As</label>
		    </div>
		    <select name="role" required>
		        <option value="admin">Admin</option>
		        <option value="customer">Customer</option>
		    </select><br><br>
		    
			<div class = "input--name">
		    	<label for="username">Email</label>
		    </div>
		    <input type="text" name="username" placeholder = "Enter your email" required><br><br>
		
			<div class = "input--name">
		    	<label for="password">Password</label>
		    </div>
		    <input type="password" name="password" placeholder = "Enter your password" required><br><br>
		    
		    <div class="options">
            	<a href="changeuserorpass.jsp">Change Password</a>
        	</div>
		
		    <input type="submit" value="Login" class = "btn">
		    
		    <p class="register">Don't have an account? <a href="registerCustomer.jsp">Sign-Up</a></p>
		    
		</form>

    </div>
	

</body>
</html>