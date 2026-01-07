package com.FeignUseProduct;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
@EnableFeignClients
@SpringBootApplication
public class FeignUseProductApplication {

	public static void main(String[] args) {
		SpringApplication.run(FeignUseProductApplication.class, args);
	}

}
