package com.example.dwi.servidor_eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class ServidorEureka {

	public static void main(String[] args) {
		SpringApplication.run(ServidorEureka.class, args);
	}

}
