package com.kodewala.practice;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class EmailSender implements Callable<Boolean> {

	@Override
	public Boolean call() {
		System.out.println("Sending the email: " + Thread.currentThread().getName());
		return true;
	}
}

public class Driver10 {
	
	public static void main(String[] args) throws InterruptedException, ExecutionException
	{
		ExecutorService es = Executors.newFixedThreadPool(4);
		
		EmailSender task = new EmailSender();
		
		Future<Boolean> res =  es.submit(task);
		System.out.println(res.get());
		
		es.shutdown();
	}
}
