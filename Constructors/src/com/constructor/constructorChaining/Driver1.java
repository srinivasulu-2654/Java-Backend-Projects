package com.constructor.constructorChaining;

class Employee{
	
	String name;
	
	public Employee(String name) {
		this.name = name;
		System.out.println(name + " is an employee");
	}
}

class Manager extends Employee {
	
	String dept;
	
	public Manager(String name,String dept) {
		super(name);
		this.dept = dept;
		System.out.println(name + " is a manager of " + dept);
	}
}

public class Driver1 {
	
	public static void main(String[] args) {
		
		Manager m = new Manager("Jay", "IT");
	}
}
