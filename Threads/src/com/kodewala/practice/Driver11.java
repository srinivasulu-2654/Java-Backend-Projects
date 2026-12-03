package com.kodewala.practice;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class EmailSender1 implements Callable<String> {
	
	@Override
	public String call() throws InterruptedException
	{
		System.out.println(Thread.currentThread().getName() + " STARTING");
		
		Thread.sleep(2000);
		
		System.out.println(Thread.currentThread().getName() + " ENDING");
		
		return "Failed to send";
	}
}

public class Driver11 {
	
	public static void main(String[] args) throws InterruptedException, ExecutionException
	{
		ExecutorService ex = Executors.newFixedThreadPool(3);
		
		EmailSender1 task = new EmailSender1();
		
		for(int i=0;i<5;i++)
		{
			Future<String> res =  ex.submit(task);
			System.out.println("Response from call() method: " + res.get());
		}
		
		ex.shutdown();
	}
}
