package com.kodewala.practice;

import java.util.Arrays;
import java.util.List;

public class Driver2 {
	
	public static void main(String[] args)
	{
		List<String> input = Arrays.asList("Banglore","Chennai","Hyderabad","Ahmedabad","Delhi","Mysore","Arunachal Pradesh");
		
		long cnt = input.stream().filter(w->w.startsWith("A")).count();
		
		long paralleStreamres = input.parallelStream().filter(w->w.startsWith("A")).count();
		
		System.out.println(cnt);
	}
}
