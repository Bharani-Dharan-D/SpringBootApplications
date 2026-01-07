package com.customer.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.customer.Dao.CustomerDao;
import com.customer.Entity.CustomerEntity;
@Service
public class CustomerService {

	@Autowired
	CustomerDao cd;
	@Autowired
    RestTemplate rt;
	public String postAll(List<CustomerEntity> a) {
		for(CustomerEntity x:a) {
			String url="http://localhost:8087/getBranch/"+x.getIfsccode();
			ResponseEntity<String> re=rt.exchange(url,HttpMethod.GET,null,String.class);
					x.setBranchname(re.getBody());
		}	
		return cd.postAll(a);
	}
}
