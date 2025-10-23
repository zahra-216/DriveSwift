<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<%@ include file="header.jsp" %>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" type="text/css" href="css/header.css">
<link rel="stylesheet" type="text/css" href="css/confirmation.css">
<link rel="stylesheet" type="text/css" href="css/footer.css">
<title>Refund Confirmation</title>
</head>
<body>
	 <!-- Hidden input to pass rental start date -->
    <input type="hidden" id="rentalStartDate" value="<%= request.getAttribute("rentalStartDate") %>" />
	
	<p>Rental cancelled successfully!!!</p>
	<div class="container"><h2>Do you want to request a refund?</h2>
		<div class="button-container">
			<button class="yes-button" onclick="checkRefund()">Yes</button>
			<button class="no-button" onclick="goTOBookings()">No</button>
	 	</div>
	 	
	</div>
	<script src="js/confirmation.js"></script>
</body>

<%@ include file="footer.jsp" %>
</html>