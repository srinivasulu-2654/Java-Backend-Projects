package com.kodewala.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver3 {
	
	public static void main(String[] args)
	{
		List<List<String>> input = Arrays.asList(Arrays.asList("Bengaluru","Chennai","Kolkata"),Arrays.asList("Pune","Bihari","Lucknow"),
				Arrays.asList("Manglore","Bellari","Bihu"));
		
		System.out.println("Before the 2D: " + input);
		
		List<String> flattenList =  input.stream().flatMap(list->list.stream()).collect(Collectors.toList());
		
		System.out.println("After the flattenMap: " + flattenList);
		
		flattenList.stream().filter(w->w.startsWith("B") && w.length() > 5).forEach(word->System.out.println(word));
	}
}
