function checkRefund() {
	
    const rentalStartDateStr = document.getElementById('rentalStartDate').value;
    const rentalStartDate = new Date(rentalStartDateStr);
    const today = new Date();

    const timeDiff = rentalStartDate.getTime() - today.getTime();
    const diffDays = Math.ceil(timeDiff / (1000 * 3600 * 24));

    if (diffDays >= 7) {
        // Redirect to mybooking.jsp with message
		window.location.href = "mybooking.jsp?msg=" + encodeURIComponent("Refund in progress. Please wait...");
    } else {
        window.location.href = "refundPolicy.jsp";
    }
}


function goTOBookings() {
    window.location.href = "MyBookings.jsp";
}
