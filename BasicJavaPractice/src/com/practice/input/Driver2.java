package com.practice.input;

import java.util.Scanner;

public class Driver2 {
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your age: ");
		
		if(sc.hasNextInt()) {
			int age = sc.nextInt();
			System.out.println("You entered : " + age);
		}
		else {
			System.out.println("Please enter the correct input:");
		}
		
		sc.close();
	}
}
