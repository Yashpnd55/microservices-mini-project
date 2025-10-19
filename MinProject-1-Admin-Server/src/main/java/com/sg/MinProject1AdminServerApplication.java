package com.sg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import de.codecentric.boot.admin.server.config.EnableAdminServer;

@SpringBootApplication
@EnableAdminServer
public class MinProject1AdminServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MinProject1AdminServerApplication.class, args);
	}

}
