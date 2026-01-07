package com.GST.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.GST.Entity.GSTEntity;
import com.GST.Repository.GSTRepository;
@Repository
public class GSTDao {
	@Autowired
	GSTRepository gr;
	public String postAll(List <GSTEntity>a) {
		gr.saveAll(a);
		return "Saved Successfully";
	}
	public List<GSTEntity> getAll() {
	return gr.findAll();		
	}
	public Integer gettax(Integer a) {
		return gr.gettax(a);
		}

}
