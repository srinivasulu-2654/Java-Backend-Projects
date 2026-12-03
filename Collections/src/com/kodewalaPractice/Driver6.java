package com.kodewalaPractice;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver6 {
	
	public static void main(String[] args)
	{
		List<String> cities = new CopyOnWriteArrayList<String>();
		
		cities.add("Chennai");
		cities.add("Bengaluru");
		cities.add("Raipur");
		cities.add("Hyderabad");
		cities.add("Kerala");
		
		
		for(String str : cities)
		{
			if(str.equals("Raipur")) {
				cities.remove(str);
			}
		}
		
		System.out.println(cities);
	}
}
