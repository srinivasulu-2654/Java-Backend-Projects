package com.kodewala.practice.ITC1;

public class SharedTask {
	
	private int value;
	private boolean hasValue = false;
	
	public synchronized void produceNums(int num) throws InterruptedException {
		
		while(hasValue) {
			wait();
		}
		
		value = num;
		hasValue = true;
		System.out.println(Thread.currentThread().getName() + " produced the value: " + value);
		notify();
	}
	
	public synchronized void consumeNum() throws InterruptedException {
		
		while(!hasValue) {
			wait();
		}
		
		System.out.println(Thread.currentThread().getName() + " consumed the value: " + value);
		
		hasValue=false;
		notify();
		
	}
}
