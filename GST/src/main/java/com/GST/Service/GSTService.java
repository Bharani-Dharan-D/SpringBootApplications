package com.GST.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GST.Dao.GSTDao;
import com.GST.Entity.GSTEntity;

@Service
public class GSTService {
	@Autowired
	GSTDao gd;
	public String postAll(List<GSTEntity>a) {
		return gd.postAll(a);
	}
	public List<GSTEntity> getAll() {
	return gd.getAll();		
	}
	public Integer gettax(Integer a) {
		return gd.gettax(a);		
		}
}
