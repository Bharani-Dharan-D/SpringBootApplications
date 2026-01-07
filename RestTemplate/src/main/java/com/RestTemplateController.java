package com;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {
@Autowired
RestTemplate rt;
@GetMapping(value="/gethello")
public String getHello() {
	String url="http://localhost:8080/get";
	ResponseEntity<String> x=rt.exchange(url,HttpMethod.GET,null,String.class);
	String a=x.getBody();
	return a;
}
@GetMapping(value="/getMax")
public String Max() {
	String url="http://localhost:8080/max/5/8";
	ResponseEntity<String> x=rt.exchange(url,HttpMethod.GET,null,String.class);
	String a=x.getBody();
	return a;
}
@GetMapping(value="/getAddition")
public Integer addition() {
	String url="http://localhost:8080/addition/5/8";
	ResponseEntity<Integer> x=rt.exchange(url,HttpMethod.GET,null,Integer.class);
	Integer a=x.getBody();
	return a;
}
@GetMapping(value="/getHello/{a}/{b}")
public String getHello(@PathVariable Integer a,@PathVariable Integer b) {
	String url="http://localhost:8080/max/"+a+"/"+b;
	ResponseEntity<String> x=rt.exchange(url,HttpMethod.GET,null,String.class);
	String a1=x.getBody();
	return a1;
}
@GetMapping(value="/getAll")
public List<PojoMobile> getAll() {
	String url="http://localhost:8081/mob/api/getAll";
	ResponseEntity<List<PojoMobile>> x=rt.exchange(url,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoMobile>>() {});
	List<PojoMobile> a=x.getBody();
	return a;
}
}