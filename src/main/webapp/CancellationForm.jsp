<%@ page import="com.system.myBookings.dao.MybookingDbUtil" %> 
<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
	<%@ include file="header.jsp" %>
    <title>Cancel Booking</title>
    <link rel="stylesheet" type="text/css" href="css/header.css">
    <link rel="stylesheet" type="text/css" href="css/CancellationForm.css">
    <link rel="stylesheet" type="text/css" href="css/footer.css">
</head>
<body>
    <div class="form-container">
    <h2>Cancel the Rental</h2>

    <%--  Display the cancellation form --%>
    <form method="post" action="InsertReasonForm">
    
        <input type="hidden" name="bookingId" value="<%= request.getParameter("bookingId") %>">
        <label for="cancellationReason">Please provide a Reason for Cancellation:</label><br>
        <textarea id="cancellationReason" name="cancellationReason" rows="2" cols="25"></textarea><br><br>
        
        <%-- Hidden fields for required data --%>
        <input type="hidden" name="userId" value="<%= session.getAttribute("userId") %>">
        <input type="hidden" name="vehicleId" value="<%= request.getParameter("vehicleId") %>">
        <input type="hidden" name="bookingDate" value="<%= request.getParameter("bookingDate") %>">
        <input type="hidden" name="rentalStartDate" value="<%= request.getParameter("rentalStartDate") %>">
        <input type="hidden" name="rentalEndDate" value="<%= request.getParameter("rentalEndDate") %>">
        <input type="hidden" name="cancelledById" value="<%= session.getAttribute("userId") %>">
        <input type="hidden" name="cancelledByType" value="User">
         <div class="button-container">
            <button type="submit">Confirm</button>
        </div>
    </form>
	</div>
    <%-- Display an error message --%>
    <% if (request.getAttribute("message") != null) { %>
        <p style="color: red;"><%= request.getAttribute("message") %></p>
    <% } %>
</body>
<%@ include file="footer.jsp" %>
</html>