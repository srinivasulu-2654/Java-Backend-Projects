package com.practice.strings;

public class Driver {
	
	public static void main(String[] args)
	{
		String s1 = "Kodewala Academy";
		String s2 = new String("Kodewala Academy");
		
		System.out.println(s1==s2); 
		
		System.out.println("Comparing the content: " +  s1.equals(s2));
		
		String s3 = s2.intern(); // reffering the object from the SCP to "avoid duplicate literals"
		
		System.out.println(s1==s3); 
	}
}
