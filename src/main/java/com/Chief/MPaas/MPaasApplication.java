package com.Chief.MPaas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class MPaasApplication {

	public static void main(String[] args) {
		SpringApplication.run(MPaasApplication.class, args);
	}

}
