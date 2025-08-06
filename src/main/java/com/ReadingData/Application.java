package com.ReadingData;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

public class Application {
	public static void main (String[]args) {
		ApplicationContext context= new ClassPathXmlApplicationContext("beans.xml");
		System.out.println("Beans Created Sucessfull....");
		JdbcTemplate template=context.getBean("template",JdbcTemplate.class);
		System.out.println("Configuration Sucessfully Completed...");
		
		
		RowMapper rowMapper =(rs,row)->{
			customers customer =new customers();
				int Id=rs.getInt("accountNumber");
			   String name=	rs.getString("name");
//				                                 -->This is Lambda Expression
			   System.out.println(Id+" "+name);
			   customer.setAccountNumber(Id);
			   customer.setName(name);
		
			return customer;
		};
		
//		customerMapping rowMapper =new customerMapping();
		customers customer=(customers) template.queryForObject("select * from customers where accountNumber=1", rowMapper);
         System.out.println(customer);
		List <customers> customerList=template.query("select * from customers", rowMapper);
		System.out.println(customerList);
	}

}
