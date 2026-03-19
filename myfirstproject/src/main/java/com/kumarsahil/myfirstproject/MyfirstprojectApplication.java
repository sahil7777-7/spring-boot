package com.kumarsahil.myfirstproject;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyfirstprojectApplication implements CommandLineRunner {

	private hello paymentservice;


	public static void main(String[] args) {
		SpringApplication.run(MyfirstprojectApplication.class, args);
	}

	@Override
	public void run(String... args) {
		String p=paymentservice.pay();
		System.out.println("Payment done: "+p);
	}
}
