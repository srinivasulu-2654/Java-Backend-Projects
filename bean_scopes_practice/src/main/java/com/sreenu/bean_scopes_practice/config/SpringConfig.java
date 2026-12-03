package com.sreenu.bean_scopes_practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.sreenu.bean_scopes_practice.beans.Payment;

@Configuration
public class SpringConfig {
		
	@Bean("payment")
//	@Scope("prototype")
	public Payment doPayment()
	{
		Payment payment = new Payment();
		payment.setRefId("Ref1234");
		return payment;
	}
}
