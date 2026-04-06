package com.cristiandev.all_springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class AllSpringbootApplication {

	static void main(String[] args) {
		SpringApplication.run(AllSpringbootApplication.class, args);
	}

}
