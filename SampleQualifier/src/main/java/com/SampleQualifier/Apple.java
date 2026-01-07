package com.SampleQualifier;

import org.springframework.stereotype.Component;

@Component("Apple")
public class Apple implements Fruits{
	public String getfruit() {
		return "Apple";
	}

}
