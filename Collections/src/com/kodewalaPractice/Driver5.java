package com.kodewalaPractice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver5 {
	
	public static void main(String[] args)
	{
		List<String> cities = new ArrayList<String>();
		
		cities.add("Chennai");
		cities.add("Bengaluru");
		cities.add("Raipur");
		cities.add("Hyderabad");
		cities.add("Kerala");
		
		
		for(String ele : cities)
		{
			if(ele.equals("Hyderabad"))
			{
				cities.remove(ele);
			}
		}
		
		System.out.println(cities);
		
		/*Iterator<String> itr = cities.iterator();
		
		while(itr.hasNext()) {
			String ele = itr.next();
			if(ele.equals("Hyderabad")) {
				itr.remove();
			}
			
			cities.add("Kochi");
		}
		
		System.out.println(cities); */
		
	}
}
