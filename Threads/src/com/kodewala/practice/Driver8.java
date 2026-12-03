package com.kodewala.practice;

import java.util.concurrent.TimeUnit; 
import java.util.concurrent.locks.ReentrantLock;



// will practice "Reentrant Lock in this

class Payment11 {
	
	public static int balance = 1000;
	
	static ReentrantLock reentrantLock = new ReentrantLock();
	
	public static void withdraw(int amount) throws InterruptedException {
		
		System.out.println(Thread.currentThread().getName() + " executing 50 lines of code here..........");
		
		boolean lockStatus = reentrantLock.tryLock(2000,TimeUnit.MILLISECONDS);
		
		System.out.println("Lock status is : " + lockStatus);
		
		if(balance >= amount)
		{
			System.out.println("Sreenu is withdrawing from: " + Thread.currentThread().getName() + " the amount : " + amount);
			
			balance = balance - amount;
			
			System.out.println("Remaining Balance = " + balance);
		}
		else {
			System.out.println("Insufficient balance for...... " + Thread.currentThread().getName());
		}
		
		reentrantLock.unlock();
	}
	
	public static int getBalance() {
    	return balance;
    }
}

class PaymentMethod extends Thread {
	
	@Override
	public void run()
	{
		try {
			Payment11.withdraw(700);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

public class Driver8 {
	
	public static void main(String[] args) throws InterruptedException
	{
		System.out.println("Driver8.main().... " + Payment11.balance);
		
		PaymentMethod phonePay = new PaymentMethod();
		phonePay.setName("PhonePay");
		
		PaymentMethod gPay = new PaymentMethod();
		gPay.setName("Gpay");
		
		phonePay.start();
		gPay.start();
		
		phonePay.join();
		gPay.join();
		
		 System.out.println("Sreenu's Final Balance is: " + Payment11.getBalance());
	}
}
