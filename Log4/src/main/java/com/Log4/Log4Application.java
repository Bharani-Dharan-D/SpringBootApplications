package com.Log4;


import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class Log4Application {
    private static Logger log=Logger.getLogger(Log4Application.class);
	public static void main(String[] args) {
		
		//BasicConfigurator.configure();	
	   PropertyConfigurator.configure("Log4j.properties");
		log.info("Application Started");
			
		SpringApplication.run(Log4Application.class, args);
	}

}
