package com.kodewala.practice;

class FirstThread extends Thread{
	
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + " STARTING.....");
		Thread.yield();
		System.out.println(Thread.currentThread().getName() + " ENDING.....");
	}
}

public class Driver9 {
	
	public static void main(String[] args)
	{
		FirstThread t1 = new FirstThread();
		t1.setName("Thread-0");
		
		FirstThread t2 = new FirstThread();
		t2.setName("Thread-1");
		
		t1.start();
		t2.start();
	}
}
