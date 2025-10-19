package com.sg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@EnableDiscoveryClient
@Slf4j
public class MinProject1IplTeamServiceApplication {

	public static void main(String[] args) {
		log.info("Start of main()");
		SpringApplication.run(MinProject1IplTeamServiceApplication.class, args);
		log.info("end of main()");
	}

}
