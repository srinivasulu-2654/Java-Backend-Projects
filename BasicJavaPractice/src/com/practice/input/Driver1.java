package com.practice.input;

import java.util.Scanner;

public class Driver1 {
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your age:");	
		int age = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter your name:");	
		String fullName = sc.nextLine();
		
		
		System.out.println("Enter your weight:");	
		int wt = sc.nextInt();
		
		System.out.println("Your full name is : " + fullName);
		System.out.println("Your age is : " + age);
		System.out.println("Your age is : " + wt);
	}
}		
