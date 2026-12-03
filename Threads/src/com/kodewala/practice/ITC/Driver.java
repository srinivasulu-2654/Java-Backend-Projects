package com.kodewala.practice.ITC;

class SharedBox {
	
	
	private int value;
	private boolean hasValue = false;
	
	public synchronized void producerBox(int num) throws InterruptedException
	{
		while(hasValue)
		{
			wait();
		}
		
		value = num;
		hasValue = true;
		System.out.println(Thread.currentThread().getName() + " has produced the value: " + value);
		notify();
	}
	
	public synchronized void consumerBox() throws InterruptedException
	{
		while(!hasValue)
		{
			wait();
		}
		
		System.out.println(Thread.currentThread().getName() + " has consumed the value: " + value);
		
		hasValue = false;	
		notify();
		
	}
}

public class Driver {
	
	public static void main(String[] args)
	{
		SharedBox sharedThread = new SharedBox();
		
		Thread producer = new Thread(() -> {
			
			for(int i=0;i<=20;i++)
			{
				try {
					sharedThread.producerBox(i);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		
		Thread consumer = new Thread(() ->{
			
			for(int i=0;i<=20;i++)
			{
				try {
					sharedThread.consumerBox();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		
		producer.setName("Producer Thread");
		consumer.setName("Consumer Thread");
		
		
		consumer.start();
		producer.start();
	}
}
