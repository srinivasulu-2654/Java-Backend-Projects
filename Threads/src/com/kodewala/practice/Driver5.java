package com.kodewala.practice;

class SharedTask{
	
	synchronized void printNums()
	{
		for(int i=0;i<=20;i++)
		{
			System.out.println("Printing the number is: " + i + Thread.currentThread().getName());
		}
	}
}

class PrinterThread extends Thread {
	
	SharedTask task;
	
	public PrinterThread(SharedTask task) {
		this.task = task;
	}
	
	@Override
	public void run() {
		task.printNums();
	}
}

public class Driver5 {
	
	public static void main(String[] args) 
	{
		SharedTask task = new SharedTask();
		
		PrinterThread t1 = new PrinterThread(task);
		t1.start();
		

		
		PrinterThread t2 = new PrinterThread(task);
		t2.start();
	}
}
