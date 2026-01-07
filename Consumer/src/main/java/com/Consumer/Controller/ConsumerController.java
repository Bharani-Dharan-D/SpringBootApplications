package com.Consumer.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ConsumerController {
	@Autowired
	ConsumerConfig cc;
	@GetMapping(value = "/getsearch")
	public List<String> getbyBrand() {
		return cc.getAll();
	}
}
