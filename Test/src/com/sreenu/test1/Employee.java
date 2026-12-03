package com.sreenu.test1;

public class Employee {
	
	private String firstName;
	private String lastName;
	private String email;
	private String empId;
	private Address address;
	
	public Employee(String firstName, String lastName, String email,String empId,Address address)
	{
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.empId = empId;
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [firstName=" + firstName + ", lastName=" + lastName + ", email=" + email + ", empId=" + empId
				+ ", address=" + address + "]";
	}
	
	
}
