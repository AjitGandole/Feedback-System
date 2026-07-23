package com.ajit.feedback;

import java.sql.Connection;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class FeedbackSystemApplication  implements CommandLineRunner {
    @Autowired
    private DataSource dataSource;
	public static void main(String[] args) {
		SpringApplication.run(FeedbackSystemApplication.class, args);
	}
	
	   @Override
	    public void run(String... args) throws Exception {
	        Connection connection = dataSource.getConnection();

	        if (connection != null) {
	            System.out.println("Database connected successfully.");
	        }

	        connection.close();
	    }

}
