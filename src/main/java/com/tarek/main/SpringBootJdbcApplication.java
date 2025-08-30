package com.tarek.main;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.tarek.main.Functionality.Functionality;



@SpringBootApplication
public class SpringBootJdbcApplication implements CommandLineRunner {
  
	
	@Autowired
	Functionality f;
	public static void main(String[] args) {
            
		SpringApplication.run(SpringBootJdbcApplication.class, args);
      
	}

	@Override
	public void run(String... args) throws Exception {
		
	
		f.strat();
	     
		
		     
	}

}
