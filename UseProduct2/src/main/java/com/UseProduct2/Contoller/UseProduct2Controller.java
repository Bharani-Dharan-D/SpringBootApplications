package com.UseProduct2.Contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.UseProduct2.Entity.UseProduct2Entity;
import com.UseProduct2.Service.UseProduct2Service;

@RestController
public class UseProduct2Controller {
	@Autowired
	RestTemplate rt;
	@Autowired
	UseProduct2Service us;
	@PostMapping(value="/postAll")
	public String postAll(){
		String url1="http://localhost:8083/pro/api/getAll";
		String url2="http://localhost:8084/gst/api/gettax/";
		List<UseProduct2Entity>x=rt.exchange(url1, HttpMethod.GET,null,new ParameterizedTypeReference<List<UseProduct2Entity>>() {}).getBody();
		x.forEach(y->{
			int b=rt.exchange(url2+y.getHsnCode(),HttpMethod.GET,null,Integer.class).getBody();
			y.setPrice(y.getPrice()+y.getPrice()*b/100);
		});
		return us.postAll(x);
		
	}

}
