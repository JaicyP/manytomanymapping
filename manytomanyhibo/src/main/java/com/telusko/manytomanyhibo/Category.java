package com.telusko.manytomanyhibo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Category {
	
	@Id
	private int cId;
	private String title;
	
	@ManyToMany(cascade=CascadeType.ALL)
	private List<Product> products=new ArrayList<Product>();

	
	public Category() {
		
	}

	public Category(int cId, String title, List<Product> products) {
		super();
		this.cId = cId;
		this.title = title;
		this.products = products;
	}

	public int getcId() {
		return cId;
	}

	public void setcId(int cId) {
		this.cId = cId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	@Override
	public String toString() {
		return "Category [cId=" + cId + ", title=" + title + ", products=" + products + "]";
	}
	
	
	

}
