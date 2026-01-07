package com.FeignUseProduct;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
@FeignClient(name="Product", url="http://localhost:8083/pro/api")
public interface FeignProduct {
	
	@GetMapping(value="getAll")
	public List<PojoProduct> getAll();

}
