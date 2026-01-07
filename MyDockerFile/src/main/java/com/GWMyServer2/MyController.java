package com.GWMyServer2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	@GetMapping(value="/hi")
	public String getHello() {
		return "Hello World";
	}

}
