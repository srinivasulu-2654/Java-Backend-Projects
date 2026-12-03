package com.sreenu.com.Junit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class CalculationTest  {
	
	@Test
	public void testSalaryBelow5k() {
		
		Calculation salary = new Calculation();
		
		String expectedMessage = "Less than 5k not allowed to testing";
		
		Map<String, Object> mp = salary.calculateSalary(4000);
		
		String errorMessage =  (String) mp.get("Error");
		
		assertEquals(expectedMessage, errorMessage);
	}
	
	@Test
	public void testSalaryBelow10k() {
		
		Calculation salary = new Calculation();
		
		int expectedCTC = 9000;
		
		Map<String, Object> mp = salary.calculateSalary(9000);
		
		int actualCTC = (int) mp.get("CTC");
		
		assertEquals(expectedCTC, actualCTC);
	}
	
	@Test
	public void testSalaryAbove10k() {
		
		Calculation salary = new Calculation();
		
		int expectedCTC = 26400;
		
		Map<String,Object> mp = salary.calculateSalary(24000);
		
		int actualCTC = (int) mp.get("CTC");
		
		assertEquals(expectedCTC,actualCTC);
	}
}
