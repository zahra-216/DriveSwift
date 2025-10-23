<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Booking Form</title>
	
	<link rel = "stylesheet" href = "css/booking.css">
</head>
<body>
	<!-- include the header.jsp file -->
	<jsp:include page = "header.jsp"/>
	
	<div class = "main_container">
		<div class = "booking_container">

		<%			
			String vehicleId = (String) request.getParameter("vehicleId");
			String loggedInUserID = (String) session.getAttribute("userID");
			
			if (loggedInUserID == null) {
				out.println("<script>alert('Please log in to make a booking.'); window.location.href='login.jsp';</script>");
				return; //stop further processing
			}		
		%>

		<h2 class = "booking_header">Booking Details</h2>
		<form action = "booking" method = "post" class = "booking-form">
			<div class = "input-name">User ID</div>
			<input type = "text" name = "userID" value = "<%= loggedInUserID %>" readonly> <br>
			
			<div class = "input-name">Vehicle ID</div>
			<input type = "text" name = "vehicleID" value = "<%= vehicleId %>" readonly> <br>
			
			<div class = "input-name">Booking Date</div>
			<input type = "date" name = "bDate" required> <br>
			
			<div class = "input-name">Pick-Up Date</div>
			<input type = "date" name = "startDate" required> <br>
			
			<div class = "input-name">Drop Date</div>
			<input type = "date" name = "endDate" required> <br>
			
			<input type = "submit" name = "btn" value = "Confirm Booking" class = "btn">
		</form>
		
		</div>
	</div>
	
	<!-- include the java script file -->
	<script src = "js/booking.js"></script>
	
	<!-- include the header.jsp file -->
	<jsp:include page = "footer.jsp"/>

</body>
</html>