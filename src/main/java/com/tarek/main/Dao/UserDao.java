package com.tarek.main.Dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.tarek.main.entity.UserRowMapper;
import com.tarek.main.entity.Users;

@Repository
public class UserDao {
    
	@Autowired
	private JdbcTemplate jdbctemplate;
	@Autowired
	private UserRowMapper userRM;
	
	public boolean insertUser(Users user)
	{
		boolean status= false;
		
		
		try {
			String sql= "insert into users values(?,?,?,?)";
		int count=	jdbctemplate.update(sql,user.getName(),user.getEmail(),user.getGender(),user.getCity());
		if(count>0)
		{
			status= true;
		}else
		{
			status = false;
		}

		}
		catch(CannotGetJdbcConnectionException ex)
		{
			
			System.out.println("Connetion Problem");
		}
		
		return status;
				
	}
	
    // Update 
	public boolean updteUserName(Users user)
	{
		boolean status= false;
		
		
		try {
			String sql= "update users set name= ? where email=?";
		int count=	jdbctemplate.update(sql,user.getName(),user.getEmail());
		if(count>0)
		{
			status= true;
		}else
		{
			status = false;
		}

		}
		catch(CannotGetJdbcConnectionException ex)
		{
			
			System.out.println("Connetion Problem");
		}
		
		return status;
				
	}

	public boolean updteUserCity(Users user)
	{
		boolean status= false;
		
		
		try {
			String sql= "update users set city= ? where email=?";
		int count=	jdbctemplate.update(sql,user.getCity(),user.getEmail());
		if(count>0)
		{
			status= true;
		}else
		{
			status = false;
		}

		}
		catch(CannotGetJdbcConnectionException ex)
		{
			
			System.out.println("Connetion Problem");
		}
		
		return status;
				
	}
	//Delete user
	public boolean daleteUser(String email)
	{
		boolean status= false;
		
		
		try {
			
			String sql= "delete from users where email=?";
		int count=	jdbctemplate.update(sql,email);
		if(count>0)
		{
			status= true;
		}else
		{
			status = false;
		}

		}
	
		catch(EmptyResultDataAccessException ex)
		{
			System.out.println("Incorrect Email");
		}
		catch(CannotGetJdbcConnectionException ex)
		{
			
			System.out.println("Connetion Problem");
		}
		
		return status;
				
	}
	//select single object
	
	public Users selectUser(String email)
	{
	    try {
	    	String sql = "select * from users where email=?";
		    return jdbctemplate.queryForObject(sql, userRM,email);
			
	    }
	    catch (DataAccessException ex)
	    {
	    	System.out.println(ex);
	    	return null;
	    }
		
	}
	public List<Users> selectAllUser()
	{
	    try {
	    	String sql = "select * from users";
		    return jdbctemplate.query(sql, userRM);
			
	    }
	    catch (DataAccessException ex)
	    {
	    	System.out.println(ex);
	    	return null;
	    }
		
	}
	
	

}
