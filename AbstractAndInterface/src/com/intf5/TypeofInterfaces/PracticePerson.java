package com.intf5.TypeofInterfaces;

public class PracticePerson implements Cloneable{
	
	String name;
	
	public PracticePerson(String name) {
		this.name = name;
	}
	
	@Override
	public PracticePerson clone() throws CloneNotSupportedException {
		
		return (PracticePerson) super.clone();
	}
	
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		PracticePerson p = new PracticePerson("Sreenu");
		PracticePerson p1 = p.clone();
		
		System.out.println("p: " + p.name);
		System.out.println("p1: " + p1.name);
		
		System.out.println(p==p1);
		
		if(p instanceof Cloneable) {
			System.out.println("p is type of Cloneable");
		} 
		
		else {
			System.out.println("p is not type of Cloneable");
		}
	}
}
