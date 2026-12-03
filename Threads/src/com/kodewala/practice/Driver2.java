package com.kodewala.practice;

class MyThread11 implements Runnable {

	@Override
	public void run() {
		
		System.out.println("MyThread.run().....Starting at 9AM....");
		
		System.out.println("MyThread.run()..");
		System.out.println("MyThread.run()..");
		System.out.println("MyThread.run()..");
		System.out.println("MyThread.run()..");
		
		System.out.println("MyThread.run()......Ending at 6PM.......");
	}
	
	
}

public class Driver2 {
	
	public static void main(String[] args)
	{
		MyThread11 thread = new MyThread11();
		
		Thread t1 = new Thread(thread);
		
		t1.start();
	}
}
