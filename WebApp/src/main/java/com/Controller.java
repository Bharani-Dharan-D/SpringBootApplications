package com;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Controller {
	@GetMapping(value="/get")
	public String getHello() {
		return "Hello World";
	}
	@GetMapping(value="/getName/{a}")
	public String getName1(@PathVariable String a) {
		return "Hello "+a;
	}
	@GetMapping(value="/addition/{a}/{b}")
	public int addition(@PathVariable int a, @PathVariable int b) {
		return a+b;
	}
	@GetMapping(value="/max/{a}/{b}")
	public String maximum(@PathVariable int a, @PathVariable int b) {
		if(a>b)
		return "Max is:"+a;
		else
		return "Max is:"+b;
			
	}
	@GetMapping(value="/login/{a}/{b}")
	public String login(@PathVariable String a, @PathVariable String b) {
		if(a.equals("OneSoft")&& b.equals("OneSoft@9040"))
		return "Login Successful";
		else
		return "Login UnSuccessful";
	}
	@GetMapping(value="/login1")
	public String login1(@RequestParam String a, @RequestParam String b) {
		if(a.equals("OneSoft")&& b.equals("OneSoft@9040"))
		return "Login Successful";
		else
		return "Login UnSuccessful";
			
	}
	@GetMapping(value="/getAll")
	public Employee getAll(@RequestBody Employee a) {
		
		return a;
}
	@GetMapping(value="/getValue")
	public List<Employee> getValue(@RequestBody List<Employee> a) {
		
		return a;
}
	@GetMapping(value="/ArrMax/{a}")
	public int ArrMax(@PathVariable List<Integer>a) {
		int t=0;
	for(int i=0;i<a.size();i++)
		t=t+a.get(i);
		return t;
	}
	
}