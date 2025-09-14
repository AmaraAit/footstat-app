package com.amara.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication

public class EquipesServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EquipesServiceApplication.class, args);

	}

}
