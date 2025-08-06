package com.ReadingData;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class customerMapping implements RowMapper {

	@Override
	public customers mapRow(ResultSet rs, int rowNum)  {
		customers customer =new customers();
		try {
			int Id=rs.getInt("accountNumber");
		   String name=	rs.getString("name");
		   
		   System.out.println(Id+" "+name);  
		   customer.setAccountNumber(Id);
		   customer.setName(name);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return customer;
	}

}
