package com.system.util;

public class LoginUtil {
	
	public static boolean areCredentialsProvided(String username, String password) {
		return username != null && !username.trim().isEmpty() && password != null && !password.trim().isEmpty();
    }
}
