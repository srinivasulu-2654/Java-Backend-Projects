package com.kodewala.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Driver7 {

	public static void main(String[] args)
	{
		List<Integer> input = Arrays.asList(10,4,5,6,6,7,8);
		
		Optional<Integer> res = input.stream().findFirst();
		
		System.out.println(res.get());
	}
}
