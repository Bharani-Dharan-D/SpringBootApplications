package com.GWMyServer2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GwMyServer2Application {

	public static void main(String[] args) {
		SpringApplication.run(GwMyServer2Application.class, args);
	}

}
