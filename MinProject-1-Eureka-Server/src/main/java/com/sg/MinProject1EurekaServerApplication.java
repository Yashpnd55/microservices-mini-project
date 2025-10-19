package com.sg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class MinProject1EurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MinProject1EurekaServerApplication.class, args);
	}

}
