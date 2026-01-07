package com.Bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.Entity.BankEntity;
import com.Bank.Service.BankService;

@RestController
public class BankController {
	@Autowired
	BankService bs;
	@PostMapping(value="/postAll")
	public String postAll(@RequestBody List<BankEntity>a)
	{
		return bs.postAll(a);
	}
	@GetMapping(value="/getAll")
	public List<BankEntity> getAll(){
		return bs.getAll();
	}
	@GetMapping(value="/getBranch/{a}")
	public String getbranch(@PathVariable String a){
		return bs.getBranch(a);
	}

}
