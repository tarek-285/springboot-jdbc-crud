package com.tarek.main.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.tarek.main.Dao.UserDao;
import com.tarek.main.entity.Users;

@Service
public class UserService {
	@Autowired
	private UserDao userDao;
	
	public void registerUser(Users user)
	{
		boolean status=userDao.insertUser(user);
		if(status==true)
		{
			System.out.println("User Registration Successful");
			
		}else {
			System.out.println("User not inserted Due to some error");
			
		}
	
		
	}
	//Update
	public void updateUserName(Users user)
	{
		boolean status=userDao.updteUserName(user);
		
		if(status==true)
		{
			System.out.println("Name updated Successfully !");
			
		}else {
			System.out.println("User not inserted Due to some error");
		
			
		}
	}
		public void  updateUserCity(Users user)
		{
			boolean status=userDao.updteUserCity(user);
			
			if(status==true)
			{
				System.out.println("City updated Successfully !");
				
			}else {
				System.out.println("User not inserted Due to some error");
			
				
			}
		
	}
	//delete 
	public void deleteUser(String email)
	{
		boolean status=userDao.daleteUser(email);
		
		if(status==true)
		{
			System.out.println("Users deleted Successfully !");
			
		}else {
			System.out.println("Try Again");
			
			
		}
	
		
	}
	
	//Find user by email
	public void findByEmail(String email)
	{
		Users user= userDao.selectUser(email);
		if(user==null)
		{
			System.out.println("Incorrect Email");
		}
		else
		{

			 System.out.println("Name : "+user.getName());
			 System.out.println("Email: "+user.getEmail());
			 System.out.println("Gender: "+user.getGender());
			 System.out.println("City: "+user.getCity());
		}

	}
	public void ViewAllUsers()
	{
		List<Users> users= userDao.selectAllUser();
		if(users==null)
		{
			System.out.println("No user exist!");
		}
		else
			
		{
			int count=1;
   
			for(Users user: users)
				
			{ 
			  System.out.println("User: "+count);
			 System.out.println("Name : "+user.getName());
			 System.out.println("Email: "+user.getEmail());
			 System.out.println("Gender: "+user.getGender());
			 System.out.println("City: "+user.getCity()+"\n---------------------------------------");
			count++;
			}
		}

	}
	
	
	

}
