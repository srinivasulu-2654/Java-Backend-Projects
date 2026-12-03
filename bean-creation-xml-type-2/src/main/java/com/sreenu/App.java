package com.sreenu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.sreenu.bean.Account;

public class App 
{
    public static void main( String[] args )
    {
    	String bean_def_file = "beans.xml";
    	
        ApplicationContext context = new ClassPathXmlApplicationContext(bean_def_file);
        
        Account account =  (Account) context.getBean("acc");
        Account account1 =  (Account) context.getBean("acc1");
        
        account.doSomething();
        account1.doSomething();
    }
}
