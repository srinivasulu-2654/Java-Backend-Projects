package com.kodewala.practice;

class Cook extends Thread {
	
	@Override
	public void run()
	{
		System.out.println("Food is being preparing.... " + Thread.currentThread().getName());
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Food preparaion is done..... " + Thread.currentThread().getName());
	}
}

public class Driver4 {

	public static void main(String[] args) throws InterruptedException {
		
		Thread.currentThread().setName("Waiter");
		
		System.out.println("Waiter took the order..... " + Thread.currentThread().getName());
		
		Cook t1 = new Cook();
		t1.setName("cooker");
		t1.start();
		
		t1.join();
		
		System.out.println("Waiter started serving the food.... " + Thread.currentThread().getName());
	}

}
