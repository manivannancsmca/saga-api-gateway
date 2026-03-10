package com.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SagaApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(SagaApiGatewayApplication.class, args);
	}

}
