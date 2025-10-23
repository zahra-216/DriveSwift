<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<%@ include file="header.jsp" %>
    <title>Edit Booking Date</title>
    <link rel="stylesheet" type="text/css" href="css/header.css">
    <link rel="stylesheet" href="css/editDate.css">
    <link rel="stylesheet" type="text/css" href="css/footer.css">
</head>
<body>
	<div class="form-container">
    <h2>Edit Rental Dates</h2><br>
    <form action="EditDateServlet" method="post">
        <input type="hidden" name="bookingId" value="${param.bookingId}">
        
        <label for="rentalStartDate">New Rental Start Date:</label>
        <input type="date" name="rentalStartDate" required><br><br>
        
        <label for="rentalEndDate">New Rental End Date:</label>
        <input type="date" name="rentalEndDate" required><br><br>
        
        <button type="submit">Submit</button>
    </form>
    </div>
</body>
<%@ include file="footer.jsp" %>
</html>
