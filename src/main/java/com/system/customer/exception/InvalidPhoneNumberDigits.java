package com.system.customer.exception;

public class InvalidPhoneNumberDigits extends Exception{
	private static final long serialVersionUID = 1L;

	public InvalidPhoneNumberDigits(String message) {
        super(message);
    }
}
