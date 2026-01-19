package com.phegon.PhegonAirline;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class PhegonAirlineApplication {

	public static void main(String[] args) {

		SpringApplication.run(PhegonAirlineApplication.class, args);
	}

}
