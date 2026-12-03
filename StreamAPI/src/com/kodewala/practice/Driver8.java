package com.kodewala.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Driver8 {

	public static void main(String[] args) {
		
		
		// find the 2nd highest salary
		
		List<Integer> input = Arrays.asList(10,4,5,6,6,7,8);
		
		Optional<Integer> res =  input.stream().distinct().sorted((a,b)->(b-a)).skip(1).findFirst();
		
		System.out.println(res.get());

	}

}
