package com.mnc.auth;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
@SpringBootApplication
@ComponentScan(basePackages = "com.mnc.auth") 
public class UserAuthenticationMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserAuthenticationMicroserviceApplication.class, args);
	}

}
