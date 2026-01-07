package com.Log4.Controller;


import org.apache.log4j.BasicConfigurator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

@RestController
public class Log4Controller {
public static Logger log=Logger.getLogger(Log4Controller.class);
	@GetMapping(value="/hello")
	public String getDet() {
		//BasicConfigurator.configure();
		PropertyConfigurator.configure("Log4j.properties");
		log.info("Request Received");
	     return "Hello World";
	}
}
