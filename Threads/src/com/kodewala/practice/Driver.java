package com.kodewala.practice;

class MyThread extends Thread {
	
	@Override
	public void run() {
		System.out.println("MyThread()......Executing " + Thread.currentThread().getName());
		Payment pay = new Payment();
		pay.doPayment();
	}
}

public class Driver {
	
	public static void main(String[] args)
	{
		
		System.out.println("Driver.main()......Starting " + Thread.currentThread().getName());
		
		MyThread t1 = new MyThread();
		t1.setName("T1");
		t1.start();
		
		MyThread t2 = new MyThread();
		t2.setName("T2");
		t2.start();
		
		System.out.println("Driver.main()......Ending " + Thread.currentThread().getName());
	}
}

class Payment {
	public void doPayment() {
		System.out.println("Payment.doPayment()..... " + Thread.currentThread().getName());
	}
}
