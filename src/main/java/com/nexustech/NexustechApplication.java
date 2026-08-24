package com.nexustech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.nexustech")
public class NexustechApplication {

	public static void main(String[] args) {
		SpringApplication.run(NexustechApplication.class, args);
	}

}
