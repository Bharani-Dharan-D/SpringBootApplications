package com.Bank.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bank.Dao.BankDao;
import com.Bank.Entity.BankEntity;

@Service
public class BankService {
	@Autowired
	BankDao br;
	public String postAll(List<BankEntity> a) {
		return br.postAll(a);
	}
	public List<BankEntity> getAll(){
		return br.getAll();
	}
	public String getBranch(String a){
		return br.getBranch(a);
	}
}
