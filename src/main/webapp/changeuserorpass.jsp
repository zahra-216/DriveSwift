    <%@ page language="java" contentType="text/html; charset=UTF-8"
        pageEncoding="UTF-8"%>
    <!DOCTYPE html>
    <html>
    <head>
    <meta charset="UTF-8">
    <title>Change Password</title>
    <link rel="stylesheet" type="text/css" href="css/login.css">
    </head>
    <body>
    
    	<div class="login-container">
	       <form action="LoginServlet" method="post">
			    <input type="hidden" name="action" value="changePassword">
			
			    <label for="username">Current Username (Email):</label>
			    <input type="text" id="username" name="username" required><br><br>
			
			    <label for="role">Role:</label>
			    <select id="role" name="role" required>
			        <option value="admin">Admin</option>
			        <option value="customer">Customer</option>
			    </select><br><br>
			
			    <label for="password">Current Password:</label>
			    <input type="password" id="password" name="password" required><br><br>
			
			    <label for="newpassword">New Password:</label>
			    <input type="password" id="newpassword" name="newpassword" required><br><br>
			
			    <input type="submit" name="submit" value="Change Password">
			</form>

	    </div>
    </body>
    </html>
    