package com.kodewala.practice.ITC1;

public class Consumer extends Thread{
	
	SharedTask task;
	
	public Consumer(SharedTask task)
	{
		this.task = task;
	}
	
	@Override
	public void run()
	{
		for(int i=0;i<=20;i++)
		{
			try {
				task.consumeNum();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
