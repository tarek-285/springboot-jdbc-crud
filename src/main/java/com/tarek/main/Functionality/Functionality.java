package com.tarek.main.Functionality;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import com.tarek.main.Service.UserService;
import com.tarek.main.entity.Users;

@Component
public class Functionality {
	
	
	@Autowired
	private UserService us;
	@Autowired
	Users user;
	
	Scanner sc=new Scanner(System.in);
	public void strat()
	{
		boolean exit =true;
		while(exit)
		{
		
			System.out.println("--------------\n1. Create Account\n2. Change Name\n3. Change City \n4. Delete User \n5. Find User\n6. View All Users \n7. Exit\n----------");
			System.out.print("Enter menu: ");
			String option=sc.nextLine();
			exit=funtonality(option);
			
		}
		System.out.println("Thank You !");
		
	}
	
	public boolean funtonality(String option)
	{
		switch(option)
		{
		case "1":
	      us.registerUser(collectUserData());
		return true;
		case "2":
			us.updateUserName(updateName());
		return true;
		 
		case "3":
             us.updateUserCity(updateCity());
		return true;
		case "4":	
		us.deleteUser(collectEmail());	
		return true;
		case "5":
			us.findByEmail(collectEmail());
		return true;
		case "6":
			us.ViewAllUsers();
		return true;
		
		case "7" :
		return false;
		default :
		System.out.println("Invalid Option");
		return true;
		
		}
		
		
	}
	
	public Users collectUserData()
	{
		System.out.print("Enter your Name: ");
		String name =sc.nextLine();
		System.out.print("Enter your Email: ");
		String email =sc.nextLine();
		System.out.print("Enter your gender: ");
		String gender =sc.nextLine();
		System.out.print("Enter your city: ");
		String city=sc.nextLine();
		user.setName(name);
		user.setCity(city);
		user.setEmail(email);
		user.setGender(gender);
		return user;
		
	}
	
	public Users updateName()
	{
		System.out.print("Enter your Name: ");
		String name =sc.nextLine();
		System.out.print("Enter your Email: ");
		String email =sc.nextLine();
	     user.setName(name);
	     user.setEmail(email);
		
		
	     return user;
	}
	public Users updateCity()
	{
		System.out.print("Enter your City: ");
		String city =sc.nextLine();
		System.out.print("Enter your Email: ");
		String email =sc.nextLine();
		user.setCity(city);
		user.setEmail(email);
	  
	     return user;
	}
	public String collectEmail()
	{
		System.out.print("Enter your Email: ");
	    return sc.nextLine();
	}
	
	
	


}
