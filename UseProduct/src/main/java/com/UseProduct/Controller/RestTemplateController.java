package com.UseProduct.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.UseProduct.PojoProduct;

@RestController
public class RestTemplateController {
	@Autowired
	RestTemplate rt;
	@GetMapping(value="/getAllProd")
	public List<PojoProduct> getAll(){
		String url1="http://localhost:8083/pro/api/getAll";
		String url2="http://localhost:8084/gst/api/gettax/";
		List<PojoProduct>x=rt.exchange(url1,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoProduct>>() {}).getBody();
		x.forEach(y->{
			Integer b=rt.exchange(url2+y.getHsnCode(),HttpMethod.GET,null,Integer.class).getBody();
			y.setPrice(y.getPrice()+(y.getPrice() *b/100));
		});
		return x;
	}

}
