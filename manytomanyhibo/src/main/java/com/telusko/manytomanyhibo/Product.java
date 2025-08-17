package com.telusko.manytomanyhibo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Product {
	
	@Id
	private int pId;
	private String productName;
	
	@ManyToMany(mappedBy="products")
	private List<Category> categories=new ArrayList<Category>();

	public Product(int pId, String productName) {
		super();
		this.pId = pId;
		this.productName = productName;
		
	}

	public Product() {
		
	}

	public int getpId() {
		return pId;
	}

	public void setpId(int pId) {
		this.pId = pId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	@Override
	public String toString() {
		return "Product [pId=" + pId + ", productName=" + productName + ", categories=" + categories + "]";
	}
	
	

}
