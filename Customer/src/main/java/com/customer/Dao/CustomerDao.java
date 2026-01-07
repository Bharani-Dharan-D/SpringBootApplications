package com.customer.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import com.customer.Entity.CustomerEntity;
import com.customer.Repository.CustomerRepository;
@Repository
public class CustomerDao {
	@Autowired
	RestTemplate rt;
	@Autowired
	CustomerRepository cr;
	
	public String postAll(List<CustomerEntity> a) {
		cr.saveAll(a);
		return "Saved Successfully";
	}
	
}
