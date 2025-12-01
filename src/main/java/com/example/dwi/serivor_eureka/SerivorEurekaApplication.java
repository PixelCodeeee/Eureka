package com.example.dwi.serivor_eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class SerivorEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SerivorEurekaApplication.class, args);
	}

}
