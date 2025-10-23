<%@ page import="com.system.myBookings.dao.MybookingDbUtil" %> 
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<%@ include file="header.jsp" %>
<title>My Bookings</title>
<link rel="stylesheet" type="text/css" href="css/header.css">
<link rel="stylesheet" type="text/css" href="css/MyBookings.css">
<link rel="stylesheet" type="text/css" href="css/footer.css">
</head>
<body>

	<h1>My Bookings</h1>
	
	<%
    String msg = request.getParameter("msg");
    if (msg != null) {
%>
    <div style="color: green; font-weight: bold; padding: 10px; background-color: #e7fbe7; border: 1px solid #b6e6b6;">
        <%= msg %>
    </div>
<%
    }
%>

	<form action="MyBookings" method="post">
	
	<c:if test="${not empty errorMessage}">
		<p style="color:red;">${errorMessage}</p> </c:if>
	<c:if test="${not empty Bookings}">
		<c:forEach var="booking" items="${bookings}" >
			<div class="detail-box">
				<label class="label">Booking ID:</label>
					<input type="text" value="${Bookings.booking_id}" readonly><br><br>
				<label class="label">Vehicle ID:</label>
					<input type="text" value="${Bookings.vehicle_id}" readonly><br><br>
				<label class="label">Booked on:</label>
					<input type="text" value="${Bookings.booking_date}" readonly><br><br>
				<label class="label">Rental starts on:</label>
					<input type="text" value="${Bookings.rental_start_date}" readonly><br><br>
				<label class="label">Rental ends on:</label>
					<input type="text" value="${Bookings.rental_end_date}" readonly><br><br>
			</div>
			<div class="button-container">
  				<button type="button" onclick="window.location.href='editDate.jsp'">Edit</button>
  				<button type="button" onclick="window.location.href='CancellationForm.jsp'">Cancel Rental</button>
			</div>
		</c:forEach>
	</c:if>
	</form>
	<c:if test="${empty Bookings and empty errorMessage}">
		<p>No bookings found.</p>
	</c:if>
	
</body>
<%@ include file="footer.jsp" %>
</html>