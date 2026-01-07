package com.MyFeignClient;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class FeignController {
	@Autowired
	FeignReceiver fr;
	@GetMapping(value="getFeign")
	public String getFeign1() {
		return fr.getFeign();
		
	}
	@GetMapping(value="/getName/{a}")
	public String getName1(@PathVariable String a) {
		return "Hello "+a;

}
	@Autowired
	FeignStudentDetailsReceiver fs;
	@GetMapping(value="/getAllStud")
	public List<PojoStudentDetails> getFeignStudent() {
		return fs.getFeignStudent();
	}
	@Autowired
	FeignMobile fm;
	@GetMapping(value="/getMobile")
	public List<PojoMobile> getAll() {
	return fm.getAll();		
	}
	@GetMapping(value="/getMobile/{a}")
	public PojoMobile getById(@PathVariable Integer a) {
	return fm.getById(a);		
	}
}