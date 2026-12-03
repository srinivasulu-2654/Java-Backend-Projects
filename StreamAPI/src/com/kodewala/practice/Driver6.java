package com.kodewala.practice;

import java.util.Arrays;
import java.util.List;

public class Driver6 {
	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(12,43,4,52,6,7,12,53,52,13234,89,98989,89,89,89);
		
//		 list.stream().sorted().forEach(num -> System.out.print(num + " "));
		
		// big to small
		
		list.stream().sorted((a,b)->(b-a)).forEach(num->System.out.print(num + " "));
	}
}
