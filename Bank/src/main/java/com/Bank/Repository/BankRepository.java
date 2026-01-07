package com.Bank.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Bank.Entity.BankEntity;

public interface BankRepository extends JpaRepository <BankEntity, Integer>{
@Query(value="select branchname from banktable.banktable where ifsccode=?1 ",nativeQuery=true)
public String getBranch(String a);
}
