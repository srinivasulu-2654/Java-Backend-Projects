package com.kodewalaPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Driver7 {
	
	public static void main(String[] args)
	{
		/* List<String> products = new ArrayList<String>();
		
		products.add("iphone");
		products.add("samsung");
		products.add("nokia");
		products.add("oppo");
		products.add("vivo");
		
		System.out.println(products);
		
		List<String> newProducts = Collections.unmodifiableList(products);
		
		newProducts.add("Something");
		
		System.out.println(newProducts); */
		
		Map<String, String> mp = new HashMap<String, String>();
		
		mp.put("Apple", "iphone13");
		mp.put("Samsung", "Samsung ultra s24");
		
		
		System.out.println(mp);
		
		/*Map<String, String> newProducts = Collections.synchronizedMap(mp);
		
		newProducts.put("Vivo", "vivo625");
		
		System.out.println(newProducts);*/
		
		Map<String, String> concurrentProducts = new ConcurrentHashMap<String, String>();
		
		concurrentProducts.put("Apple", "iPhone");
		concurrentProducts.put("Samsung", "S24");
		
		System.out.println(concurrentProducts);
	}
}
