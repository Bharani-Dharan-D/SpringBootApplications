package com.SampleQualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FruitController {
@Qualifier("Apple")
@Autowired
Apple a;
@GetMapping(value="/getfruit")
public String getFruit() {
	return a.getfruit();
}
}
