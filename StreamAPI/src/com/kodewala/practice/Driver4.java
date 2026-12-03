package com.kodewala.practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Driver4 {
	
	public static void main(String[] args)
	{
		List<List<String>> list = Arrays.asList(Arrays.asList("Bengaluru","Chennai","Belandur","Kochi"),
				Arrays.asList("Delhi","Chennai"),Arrays.asList("Gawhati","Kochi","Chennai"));
		
		HashSet<String> st = new HashSet<String>();
		
		List<String> res =  list.stream().flatMap(w->w.stream()).filter(word->!st.add(word)).collect(Collectors.toList());
		
		System.out.println(res);
	}
}
