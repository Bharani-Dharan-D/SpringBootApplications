package com.GWMyServer2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class GWController2 {
	@GetMapping(value="/server2")
	public String getServer2() {
			return "GateWay Controller 2";
		}

}
