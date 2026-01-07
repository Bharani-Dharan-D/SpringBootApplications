package com.MyFeignClient;
import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(name="Mobile", url="http://localhost:8081")
public interface FeignMobile {
@GetMapping(value="/mob/api/getAll")
public List<PojoMobile> getAll();
@GetMapping(value="/mob/api/getAll/{a}")
public PojoMobile getById(@PathVariable Integer a);
}
