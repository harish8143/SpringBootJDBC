package com.MainMethod;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class Application {
	public static void main (String[]args) {
	
		ApplicationContext context =new ClassPathXmlApplicationContext("beans.xml");
		System.out.println("Beans  Created Sucessfull....");
		JdbcTemplate template =context.getBean("template", JdbcTemplate.class);
		System.out.println("Configuration Completed Sucessfull.....");
//		int rows = template.update("insert into customers values (2,'Asshu'),(3,'Anshu Mithra')");
//		int rows =template.update("update customers set name='Vedansh' where accountNumber=2");
		int rows=template.update("delete from customers where name='Harish'");
		System.out.println(rows+" rows Data added to DataBase Sucessfully...");
		
		
	}

}
