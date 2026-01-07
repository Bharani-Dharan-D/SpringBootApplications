package com.Relationship;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="ordertable")
public class OrderEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int oid;
	private String oname;
	private String oaddress;
	@JoinColumn(name="orderfk", referencedColumnName  ="oid")
	@OneToMany(targetEntity =ProductEntity.class , cascade = CascadeType.ALL)
	
private List<ProductEntity> pt;
	public int getOid() {
		return oid;
	}
	public void setOid(int oid) {
		this.oid = oid;
	}
	public String getOname() {
		return oname;
	}
	public void setOname(String oname) {
		this.oname = oname;
	}
	public String getOaddress() {
		return oaddress;
	}
	public void setOaddress(String oaddress) {
		this.oaddress = oaddress;
	}
	public List<ProductEntity> getPt() {
		return pt;
	}
	public void setPt(List<ProductEntity> pt) {
		this.pt = pt;
	}
	

}
