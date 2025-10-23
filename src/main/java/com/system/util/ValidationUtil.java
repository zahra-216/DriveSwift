package com.system.util;

import com.system.customer.exception.InvalidPhoneNumberDigits;
import com.system.customer.exception.InvalidPhoneNumberStart;
import com.system.customer.exception.InvalidNIC;

public class ValidationUtil {

	public static void validateEmail(String email) throws IllegalArgumentException {
		if (email == null || !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
			throw new IllegalArgumentException("Invalid email format.");
	    }
	}

	public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberDigits, InvalidPhoneNumberStart {
	    if (phone == null || phone.length() != 10) {
	    	throw new InvalidPhoneNumberDigits("Phone number must be exactly 10 digits.");
	    }
	    
	    if (!phone.startsWith("0")) {
	        throw new InvalidPhoneNumberStart("Phone number must start with '0'.");
	    }
	}

	public static void validateNIC(String nic) throws InvalidNIC {
		if (nic == null || (!nic.matches("\\d{9}[Vv]") && !nic.matches("\\d{12}"))) {
			throw new InvalidNIC("NIC must be in valid format (old: 9 digits + V/v, new: 12 digits).");
	    }
	}

}
