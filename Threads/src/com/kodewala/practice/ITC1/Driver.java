package com.kodewala.practice.ITC1;

public class Driver {

	public static void main(String[] args) {
		
		SharedTask task = new SharedTask();
		
		Producer produce = new Producer(task);
		produce.setName("ProducerThread");
		
		Consumer consume = new Consumer(task);
		consume.setName("Consumer Thread");
		
		produce.start();
		consume.start();
	}

}
