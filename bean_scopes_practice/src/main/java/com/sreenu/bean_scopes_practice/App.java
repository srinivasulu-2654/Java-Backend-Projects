package com.sreenu.bean_scopes_practice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sreenu.bean_scopes_practice.beans.Payment;
import com.sreenu.bean_scopes_practice.config.SpringConfig;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        
        Payment payment =  (Payment) context.getBean("payment");
        
        System.out.println(payment.getRefId());
        
        Payment payment1 =  (Payment) context.getBean("payment");
        
        System.out.println(payment1.getRefId());
        
        System.out.println(payment == payment1);
    }
}
