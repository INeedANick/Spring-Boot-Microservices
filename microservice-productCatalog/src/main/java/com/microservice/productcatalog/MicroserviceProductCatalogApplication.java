package com.microservice.productcatalog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class MicroserviceProductCatalogApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceProductCatalogApplication.class, args);
	}

}
