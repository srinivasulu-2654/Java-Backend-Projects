package com.kodewala.practice;

class PrintNumbers extends Thread {
	
	@Override
	public void run() {
		
		System.out.println("PrintNumbers.run()......Running");
		
		for(int i=0;i<10;i++)
		{
			System.out.println("Number is: " + i + Thread.currentThread().getName());
			if(i==5)
			{
				System.out.println("Thread is in sleeping state.....");
				try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				System.out.println("Sleeping time over thread is gettinng executing.....");
			}
		}
	}
}

public class Driver3 {
	
	public static void main(String[] args)
	{
		PrintNumbers t1 = new PrintNumbers();
		t1.start();
	}
}
