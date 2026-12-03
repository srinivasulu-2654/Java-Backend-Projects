package com.kodewala.practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Driver5 {
	
	public static void main(String[] args)
	{
		List<Integer> list = Arrays.asList(12,43,4,52,6,7,12,53,52,13234,89,98989,89,89,89);
		
		HashSet<Integer> st = new HashSet<Integer>();
		
//		List<Integer> res =  list.stream().filter(num->!st.add(num)).collect(Collectors.toList());
		
		List<Integer> res = list.stream().distinct().collect(Collectors.toList());
		
		System.out.println(res);
	}
}
