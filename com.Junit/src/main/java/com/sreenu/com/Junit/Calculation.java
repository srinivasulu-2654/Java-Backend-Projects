package com.sreenu.com.Junit;

import java.util.HashMap;
import java.util.Map;

/**
 * Hello world!
 *
 */
public class Calculation 
{
   
	public Map<String,Object> calculateSalary(int baseSalary)
	{
		Map<String,Object> salDetails = new HashMap<String, Object>();
		
		if(baseSalary < 5000)
		{
			salDetails.put("Error", "Less than 5k not allowed to testing");
		} 
		if(baseSalary < 10000)
		{
			salDetails.put("Bonus", 0);
			salDetails.put("base", baseSalary);
			salDetails.put("tax", 0);
			salDetails.put("CTC", baseSalary);
		}
		else
		{
			int bonus = (baseSalary * 20) / 100;
			int tax = (baseSalary * 10) / 100;
			int ctc = bonus + baseSalary - tax;
			
			salDetails.put("base", baseSalary);
			salDetails.put("Bonus", bonus);
			salDetails.put("tax", tax);
			salDetails.put("CTC", ctc);
		}
		 
		return salDetails;
	} 
	
	 
}
