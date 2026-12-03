package com.kodewala.Exception5practice;

public class UserRegistration {
	
	public boolean registerUser(String _email) throws EmailAlreadyExistsException{
		
		String email = _email;
		
		boolean isRegistered = true;
		
		if(isRegistered) {
			throw new EmailAlreadyExistsException("Email id is: " + email + " already registered");
		}
		
		return true;
	}
}
