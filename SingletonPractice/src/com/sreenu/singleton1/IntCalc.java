package com.sreenu.singleton1;

public class IntCalc {
	
	private static IntCalc intCalc;
	
	private IntCalc() {
		
	}
	
	public static IntCalc getInstance()
	{
		if(intCalc == null)
		{
			System.out.println("First time creating the instance of object");
			intCalc = new IntCalc();
		}
		else
		{
			System.out.println("Object is already existed hence we can't able to create duplicate");
		}
		
		return intCalc;
	}
}
