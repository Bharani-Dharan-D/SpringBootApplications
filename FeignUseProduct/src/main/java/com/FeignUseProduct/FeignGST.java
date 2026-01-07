package com.FeignUseProduct;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(name="", url="http://localhost:8084/gst/api")
public interface FeignGST {
	
	@GetMapping(value="/gettax/{a}")
	public Integer gettax(@PathVariable Integer a);
}
