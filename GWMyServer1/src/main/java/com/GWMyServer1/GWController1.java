package com.GWMyServer1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GWController1 {
	@GetMapping(value="/server1")
public String getServer1() {
		return "GateWay Controller 1";
	}
}
