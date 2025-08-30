package com.tarek.main.entity;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.stereotype.Component;
@Component
public class UserRowMapper implements org.springframework.jdbc.core.RowMapper<Users>{

	
	@Override
	public Users mapRow(ResultSet rs, int rowNum) throws SQLException {
		  
		Users user= new Users();
		user.setName(rs.getString("name"));
		user.setEmail(rs.getString("email"));
		user.setGender(rs.getString("gender"));
		user.setCity(rs.getString("city"));
		
		return user;
	}
	
}
