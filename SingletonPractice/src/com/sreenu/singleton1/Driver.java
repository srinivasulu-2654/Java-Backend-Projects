package com.sreenu.singleton1;

public class Driver {
	
	public static void main(String[] args)
	{
		IntCalc cal = IntCalc.getInstance();
		
		IntCalc cal1 = IntCalc.getInstance();
		
		IntCalc cal2 = IntCalc.getInstance();
		
		System.out.println(cal1 == cal2);
	}
}
