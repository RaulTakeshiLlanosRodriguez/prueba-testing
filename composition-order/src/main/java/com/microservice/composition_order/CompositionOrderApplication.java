package com.microservice.composition_order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class CompositionOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(CompositionOrderApplication.class, args);
	}

}
