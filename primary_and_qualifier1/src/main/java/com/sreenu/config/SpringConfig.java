package com.sreenu.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.sreenu.beans.Employee;

@Configuration
@ComponentScan(basePackages = "com.sreenu")
public class SpringConfig {
	
	@Bean("emp1")
	@Primary
	public Employee createEmployee()
	{
		Employee emp = new Employee("Sreenu1", "vasu1");
		return emp;
	}
	
	@Bean("emp2")
	public Employee createEmployee2()
	{
		Employee emp = new Employee("Sreenu2", "vasu2");
		return emp;
	}
}
