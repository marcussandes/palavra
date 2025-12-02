package com.devmarcus.wordservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class WordServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(WordServiceApplication.class, args);
	}

}
