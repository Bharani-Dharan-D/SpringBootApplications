package com.SampleQualifier;

import org.springframework.stereotype.Component;

@Component("Banana")
public class Banana implements Fruits{
	public String getfruit() {
		return "Banana";
	}

}
