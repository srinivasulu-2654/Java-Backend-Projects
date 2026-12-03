package com.kodewala.practice;

class BankAccount {
	
	int balance = 1000;
	
	public  void withdraw(int amount)
	{
		System.out.println(Thread.currentThread().getName() + " Some other logic .......... 50 lines of code...........");
		
		synchronized(this) {
		
			if(balance >= amount) {
				
				System.out.println("Sreenu is doing " + Thread.currentThread().getName()
	                    + " is withdrawing Rs." + amount);
	
	            balance = balance - amount;
	
	            System.out.println("Remaining Balance = " + balance);
	
	        } else {
	            System.out.println(Thread.currentThread().getName()
	                    + " --> Insufficient Balance");
	        	}
		}
		
	}
	
	int getBalance() {
		return balance;
	}
}

class Customer extends Thread {
	
	BankAccount acct;
	
	public Customer(BankAccount acct) {
		this.acct = acct;
	}
	
	@Override
	public void run() {
		acct.withdraw(700);
	}
}

public class Driver7 {
	
	public static void main(String[] args)
	{
		BankAccount acct = new BankAccount();
		
		System.out.println("Sreenu's Initial Balance is: " + acct.getBalance());
		
		Customer c1 = new Customer(acct);
		c1.setName("phonePay");
		
		Customer c2 = new Customer(acct);
		c2.setName("gpay");
		
		c1.start();
		c2.start();
	}
}
