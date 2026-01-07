package com.Producter.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerController {
	@Autowired
	ProducerConfig pc;
	
	@GetMapping(value="getbrand/{a}")
	public String getbyBrand(@PathVariable String a) {
		pc.savemsg(a);
		return a;
	}
}
