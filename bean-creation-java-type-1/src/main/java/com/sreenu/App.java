package com.sreenu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sreenu.bean.Payment;
import com.sreenu.configFile.SpringConfig;

public class App 
{
    public static void main( String[] args )
    {
    	
       ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
       
       Payment pay =  (Payment) context.getBean("pay1");
       
       pay.doPayment();
    }
}
