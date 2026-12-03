package com.sreenu.test1;

public class Driver {
	
	public static void main(String[] args)
	{
		Address address = new Address("13th phase","Bengaluru","Karnataka","600097");
		
		Employee emp = new Employee("sreenu", "vas", "abc@gmail.com", "Emp1234", address);
		
		System.out.println(emp);
	}
}
