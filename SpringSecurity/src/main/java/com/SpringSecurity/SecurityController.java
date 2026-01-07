package com.SpringSecurity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {
	@GetMapping(value="/value")
	public String getvalue() {
		return "I am the user";
	}
	@GetMapping(value="/customer")
	public String getCustomer() {
		return "I am the Customer";
	}
	@GetMapping(value="/admin")
	public String getAdmin() {
		return "I am the Admin";
	}
	@GetMapping(value="/manager")
	public String getManager() {
		return "I am the Manager";
	}
}



