package com.example.demo;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext context =
        new ClassPathXmlApplicationContext("beans.xml");

Account a = (Account)context.getBean("acc1");
System.out.println(a);
		
	}

}
