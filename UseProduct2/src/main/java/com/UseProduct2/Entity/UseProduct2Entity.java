package com.UseProduct2.Entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="useprod")
public class UseProduct2Entity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int ID;
private String category;
private int hsnCode;
   private float price;
   private String prodName;
   public String getCategory() {
	return category;
   }
   public void setCategory(String category) {
	this.category = category;
   }
   public int getHsnCode() {
	return hsnCode;
   }
   public void setHsnCode(int hsnCode) {
	this.hsnCode = hsnCode;
   }
   public int getId() {
	return ID;
   }
   public void setId(int id) {
	this.ID = id;
   }
   public float getPrice() {
	return price;
   }
   public void setPrice(float price) {
	this.price = price;
   }
   public String getProdName() {
	return prodName;
   }
   public void setProdName(String prodName) {
	this.prodName = prodName;
   }

}
