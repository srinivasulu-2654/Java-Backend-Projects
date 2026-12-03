package com.oops.polymorphism;

class Payment{
	
	void processPayment(double amount) {
		System.out.println("Processing generic payment :" + amount);
	}
}

class UpiPayment extends Payment{
	
	@Override
	public void processPayment(double amount) {
		System.out.println("Processing payment through UPI: " + amount);
	}
}

class CardPayment extends Payment{
	
	@Override
	public void processPayment(double amount) {
		System.out.println("Processing payment through CC: " + amount);
	}
}

public class RunTimePoly {
	
	public static void main(String[] args) {
		Payment pay;
		pay = new Payment();
		pay.processPayment(1500);
		
		pay = new UpiPayment();
		pay.processPayment(1000);
		
		pay = new CardPayment();
		pay.processPayment(2000);
		
		pay.processPayment(3000);
	}
}
