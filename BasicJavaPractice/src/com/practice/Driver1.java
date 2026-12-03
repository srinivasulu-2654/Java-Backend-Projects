package com.practice;

public class Driver1 {
	
	private double balance;
	
	static int counter=0;
	
	public Driver1(double balance)
	{
		this.balance = balance;
		
		counter++;
	}

	public static void main(String[] args) {
		
		Driver1 b1 = new Driver1(1000);
		Driver1 b2 = new Driver1(1000);
		Driver1 b3 = new Driver1(1000);
		
		System.out.println("total number of accounts created are : " + Driver1.counter);
	}

}
