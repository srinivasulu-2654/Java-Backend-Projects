package com.kodewala.practice;

class Payment1 {
	
	int balance = 1000;
	
	public synchronized  void  withdraw(int amount)
	{
		System.out.println(Thread.currentThread().getName() + " Checking the balance: " + balance);
		
		if(balance >= amount)
		{
			System.out.println(Thread.currentThread().getName() + " is eligible for withdraw....");
			
			/*try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}*/
			
			balance = balance - amount;
			
			System.out.println(Thread.currentThread().getName() + " withdrawn amount is..... " + amount);
			System.out.println(Thread.currentThread().getName() + " balance amount is..... " + balance);
		}
		
		else {
			System.out.println(Thread.currentThread().getName() + " insufficient balance....");
		}
	}
}

public class Driver6 {
	
	public static void main(String[] args)
	{
		Payment1 pay = new Payment1();

		
		Thread t1 = new Thread(() -> {
			pay.withdraw(700);
		});
		
		Thread t2 = new Thread(() -> {
			pay.withdraw(700);
		});
		
		t1.setName("Thread-0");
		t2.setName("Thread-1");
		
		t1.start();
		t2.start();
	}
}
