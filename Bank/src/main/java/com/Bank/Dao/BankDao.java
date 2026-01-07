package com.Bank.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Bank.Entity.BankEntity;
import com.Bank.Repository.BankRepository;

@Repository
public class BankDao {
	@Autowired
	BankRepository br;
	public String postAll(List<BankEntity> a) {
		br.saveAll(a);
		return "Saved Successfully";
	}
	public List<BankEntity> getAll(){
		return br.findAll();
	}
	public String getBranch(String a){
		return br.getBranch(a);
	}

}
