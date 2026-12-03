package com.kodewalaPractice;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver2 {
	
	public static void main(String[] args) {
		
		Set<String> st = new HashSet<String>();
		
		st.add("BLR");
		st.add("Atmakur");
		st.add("Bengaluru");
		st.add("Amritsar");
		st.add("Chennai");
		st.add(null);
		
		System.out.println(st);
		
		for(String s:st)
		{
			if(s != null && s.startsWith("A")) {
				System.out.println(s);
			}
		}
		
		Iterator<String> itr = st.iterator();
		
		while(itr.hasNext()) {
			String ele = itr.next();
			if(ele != null && ele.startsWith("B")) {
				System.out.println(ele);
			}
		}
	}
}
