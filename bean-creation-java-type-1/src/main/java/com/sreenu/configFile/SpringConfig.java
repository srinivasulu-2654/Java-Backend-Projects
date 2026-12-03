package com.sreenu.configFile;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sreenu.bean.Payment;

@Configuration
public class SpringConfig {
	
	@Bean
	public Payment makePayment()
	{
		Payment payment = new Payment();
		
		payment.setRefId("Ref12345");
		payment.setStatus("Active");
		
		return payment;
	}
}
