package com.crontime.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class DbCheckApplication {

	public static void main(String[] args) {
		SpringApplication.run(DbCheckApplication.class, args);
	}

}
