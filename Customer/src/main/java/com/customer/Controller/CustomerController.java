package com.customer.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.customer.Entity.CustomerEntity;
import com.customer.Service.CustomerService;

@RestController
public class CustomerController {
	@Autowired
	CustomerService cs;
	@PostMapping(value="/postAll")
	public String postAll(@RequestBody List<CustomerEntity> a) {
		return cs.postAll(a);
	}

}
