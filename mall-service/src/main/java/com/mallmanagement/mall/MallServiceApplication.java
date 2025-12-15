package com.mallmanagement.mall;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.mallmanagement")
public class MallServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MallServiceApplication.class, args);
	}

}
