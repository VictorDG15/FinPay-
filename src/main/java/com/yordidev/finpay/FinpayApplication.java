package com.yordidev.finpay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class FinpayApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinpayApplication.class, args);
	}

}
