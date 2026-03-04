package com.dtex.maintenancemanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages="com.dtex.maintenancemanager.models")
@EnableJpaRepositories(basePackages="com.dtex.maintenancemanager.repositories")
public class API {

	public static void main(String[] args) {
		SpringApplication.run(API.class, args);
	}

}
