package com.kodewala.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Driver10 {

	public static void main(String[] args) {
		
		// find the sum of all the numbers
		
		List<Integer> nums = Arrays.asList(10,8,14,3,9,18,3,11,24);
		
//		int sum = nums.stream().reduce(0,(a,b)->(a+b)); // sum of all the numbers
		
		int sum = nums.stream().filter(num -> num%2 != 0).reduce(0,(a,b)->(a+b));
		
		System.out.println(sum);
		
		// mini
		
		Optional<Integer> mini = nums.stream().min((a,b)->a-b);
		
		System.out.println("Mini is: " + mini.get());
		
		//	maxi
		
		Optional<Integer>maxi =  nums.stream().max((a,b) -> (a-b));
		
		System.out.println("maxi is: " + maxi.get());
		
	}

}
