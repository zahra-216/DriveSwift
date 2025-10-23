//function to check if both passwords match each other
function checkPassword() {

var p1 = document.getElementById("pwd").value;
var p2 = document.getElementById("cnfrpwd").value;

	if (p1 != p2) {
		alert ('Password Mismatched!');
		return false; //prevent form submission
	}
	
	else {
		return true; //allow form submission
	}
}

//function to enable sign-up button only when the checkbox is clicked
function enableButton(){
    if(document.getElementById("checkBox").checked){
        document.getElementById("registerBtn").disabled=false;
    }
    else{
        document.getElementById("registerBtn").disabled=true;
    }
    
}

//function to validate email, nic and phone
document.querySelector('.register-form').addEventListener('submit', function (e) {
    const emailInput = document.querySelector('input[name="email"]');
    const phoneInput = document.querySelector('input[name="phone"]');
    const nicInput = document.querySelector('input[name="nic"]');

    const email = emailInput.value.trim();
    const phone = phoneInput.value.trim();
    const nic = nicInput.value.trim();

    const emailPattern = /^[A-Za-z0-9._%+-]+@(gmail|mail|email)\.com$/;
    const phonePattern = /^0\d{9}$/;
    const nicPattern = /^(\d{9}[Vv]|\d{12})$/;

    if (!emailPattern.test(email)) {
        alert("Invalid email format.");
        e.preventDefault();
        return;
    }

    if (!phonePattern.test(phone)) {
        alert("Phone number must start with 0 and contain exactly 10 digits.");
        e.preventDefault();
        return;
    }

    if (!nicPattern.test(nic)) {
        alert("NIC must be in valid format (old: 9 digits + V/v, new: 12 digits).");
        e.preventDefault();
        return;
    }
});









