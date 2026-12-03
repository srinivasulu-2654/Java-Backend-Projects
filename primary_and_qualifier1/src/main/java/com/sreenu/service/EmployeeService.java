package com.sreenu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.sreenu.beans.Employee;

@Component
public class EmployeeService {
	
	@Autowired
//	@Qualifier("emp2")
	private Employee emp;
	
	public void displayEmpDetails()
	{
		emp.display();
	}
}
