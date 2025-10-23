//get today's date
function getTodayDate() {
	const today = new Date();
	return today.toISOString().split('T')[0];
}

// this function runs when the page is fully loaded
window.onload = function() {
	const bookingDate = document.querySelector('input[name = "bDate"]');
	const pickUpDate = document.querySelector('input[name = "startDate"]');
	const dropDate = document.querySelector('input[name = "endDate"]');
	
	//set booking date to today and make it readonly
	bookingDate.value = getTodayDate();
	bookingDate.readOnly = true;
	
	//set pickup date to minimum today
	pickUpDate.min = getTodayDate(); //disables past dates in the calendar
	
	//update drop date min when pick-up date changes
	pickUpDate.addEventListener('change', function() {
		const pickDate = new Date(this.value);
		pickDate.setDate(pickDate.getDate() + 1); //drop date must be after pickup
		dropDate.min = pickDate.toISOString().split('T')[0]; //disables drop dates before the pick-up date in the calendar
	});

//validate on form submit
document.querySelector('.booking-form').addEventListener('submit', function(event) {
	const pickDate = new Date(pickUpDate.value);
	const drop = new Date(dropDate.value);
	const today = new Date();
	today.setHours(0, 0, 0, 0); //set the time portion to 0 because we only care about the date
	
	//check if pickup date is before today
	if (pickDate < today) {
		alert('Pick-Up Date must be today or a future date');
		event.preventDefault(); //prevent the form from submitting
		return;
	}
	
	//check if drop is after pickup
	if (drop <= pickDate) {
		alert('Drop Date msut be after Pick-Up Date');
		event.preventDefault(); //prevent the form from submitting
	}
});

}

