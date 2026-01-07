package com.MyFeignClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
@FeignClient(name="MyWeb", url="http://localhost:8080")
public interface FeignReceiver {
	@GetMapping(value="get")
	public String getFeign();
	@GetMapping(value="/getName/{a}")
	public String getName1( String a) ;

}
