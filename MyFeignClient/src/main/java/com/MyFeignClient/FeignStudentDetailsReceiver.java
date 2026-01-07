package com.MyFeignClient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
@FeignClient(name="StudentDetails" , url="http://localhost:8090")
public interface FeignStudentDetailsReceiver {
	@GetMapping(value="getAll")
	public List<PojoStudentDetails> getFeignStudent();

}
