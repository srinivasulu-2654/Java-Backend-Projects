package com.kodewalaPractice;


import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver4 {
	
	public static void main(String[] args)
	{
		Map<String, String> statesAndCapitals = new HashMap<String, String>();
		
		statesAndCapitals.put("TamilNadu", "Chennai");
		statesAndCapitals.put("Andhra", "Kurnool");
		statesAndCapitals.put("Telangana", "Hyderabad");
		statesAndCapitals.put("Karnataka", "Bengaluru");
		statesAndCapitals.put("Goa", "Panaji");
		
//		System.out.println(statesAndCapitals);
//		
//		System.out.println(statesAndCapitals.get("Goa"));
		
		/* 1. Using keySet()
		
		Set<String> keys = statesAndCapitals.keySet();
		
		Iterator<String> itr = keys.iterator();
		
		while(itr.hasNext())
		{
			String ele = itr.next();
			System.out.println(ele);
		} */
		
		/* 2. Using Values()
		
		Collection<String> cities = statesAndCapitals.values();
		
		Iterator<String> itr = cities.iterator();
		
		while(itr.hasNext()) {
			String ele = itr.next();
			System.out.println(ele);
		} */
		
//		3. Using entrySet()
		
		Set<Entry<String,String>> entryset = statesAndCapitals.entrySet();
		
		Iterator<Entry<String,String>> itr = entryset.iterator();
		
		while(itr.hasNext()) {
			Entry<String, String> ele = itr.next();
			System.out.println("Key is: " + ele.getKey() + " and value is: " + ele.getValue());
		}
		
		
	}
}
