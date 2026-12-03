package com.kodewalaPractice;

import java.util.Set;
import java.util.TreeSet;

class Personnn implements Comparable<Personnn>{
	
	String name;
	int age;
	
	public Personnn(String name,int age) {
		this.name = name;
		this.age=age;
	}
	
	@Override
	public int compareTo(Personnn obj) {
		
//		return this.age-obj.age; // small to big
		return obj.age - this.age;
	}
	
	
}

public class Driver3 {
	
	public static void main(String[] args)
	{
		Set<Personnn> st = new TreeSet<Personnn>();
		
		Personnn p1 = new Personnn("Sreenu", 24);
		Personnn p2 = new Personnn("govind", 3232);
		Personnn p3 = new Personnn("aravind", 425);
		Personnn p4 = new Personnn("sai", 4242);
		Personnn p5 = new Personnn("prasad", 61);
		Personnn p6 = new Personnn("yogi", 61);
		
		st.add(p1);
		st.add(p2);
		st.add(p3);
		st.add(p4);
		st.add(p5);
		st.add(p6);
		
		System.out.println(st);
		
		for(Personnn p : st) {
			System.out.println("Name is: " + p.name + " and age is: " + p.age);
		}
	}
}


