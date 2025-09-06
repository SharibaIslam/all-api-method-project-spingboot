package com.example.npSpringNew;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.npSpringNew.repositories")
@EntityScan(basePackages = "com.example.npSpringNew.entity")
public class NpSpringNewApplication {

	public static void main(String[] args) {
		SpringApplication.run(NpSpringNewApplication.class, args);
	}

}
