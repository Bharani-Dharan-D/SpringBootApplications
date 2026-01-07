package com.UseProduct2.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.UseProduct2.Dao.UseProduct2Dao;
import com.UseProduct2.Entity.UseProduct2Entity;

@Service
public class UseProduct2Service {
	@Autowired
	UseProduct2Dao ud;

	public String postAll(List<UseProduct2Entity> x) {
		
		return ud.postAll(x);
	}

}
