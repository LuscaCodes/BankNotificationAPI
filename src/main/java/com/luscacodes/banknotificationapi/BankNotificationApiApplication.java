package com.luscacodes.banknotificationapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class BankNotificationApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankNotificationApiApplication.class, args);
	}

}
