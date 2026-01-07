package com.GST.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.GST.Entity.GSTEntity;

public interface GSTRepository extends JpaRepository<GSTEntity,Integer> {
	@Query(value="SELECT tax_percantage from gstdb.gsttable where hsn_code=?1",nativeQuery=true)
	public Integer gettax(Integer a);
}
