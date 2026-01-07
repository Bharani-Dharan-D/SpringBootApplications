package com.UseProduct2.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.UseProduct2.Entity.UseProduct2Entity;
import com.UseProduct2.Repository.UseProduct2Repository;

@Repository
public class UseProduct2Dao {
	@Autowired
	UseProduct2Repository ur;

	public String postAll(List<UseProduct2Entity> x) {
		
		ur.saveAll(x);
		return "Saved Successfully";
	}


}
