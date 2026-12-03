package com.kodewala.Exception5practice;

public class Driver {
	
	public static void main(String[] args) {
		
		System.out.println("Driver.main().....START");
		
		String email = "sreenu@gmail.com";
		
		UserRegistration user = new UserRegistration();
		
		try {
			user.registerUser(email);
		} catch (EmailAlreadyExistsException e) {
			// TODO Auto-generated catch block
			
			e.printStackTrace();
			System.out.println("Email is already registered please contact the support");
		}
		
		System.out.println("Driver.main().......END");
	}
}
