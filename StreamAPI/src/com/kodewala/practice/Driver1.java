package com.kodewala.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver1 {
	
	public static void main(String[] args)
	{
		List<String> brands = Arrays.asList("samsung","lg","sony","bosch","realme","hp","apple","oppo");
		
		// Task : from a given list can you find the brand starting with 's' and convert those to upper case
		
		List<String> res = brands.stream().filter(word->word.startsWith("s")).map(word->word.toUpperCase()).collect(Collectors.toList());
		
		System.out.println(res);
	}
}
