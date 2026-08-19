package com.ul.SmartDine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SmartDineEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartDineEurekaServerApplication.class, args);
	}

}
