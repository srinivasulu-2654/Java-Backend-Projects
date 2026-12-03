package com.kodewala.practice.ITC1;

public class Producer extends Thread{
	
	SharedTask task;
	
	public Producer(SharedTask task)
	{
		this.task = task;
	}
	
	@Override
	public void run()
	{
		for(int i=0;i<=20;i++)
		{
			try {
				task.produceNums(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
