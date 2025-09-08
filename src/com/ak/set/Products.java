package com.ak.set;

public class Products implements Comparable<Products>{

	private Integer product_id;
	private String product_name;
	private Double product_price;
	
	public Integer getProduct_id() {
		return product_id;
	}
	public void setProduct_id(Integer product_id) {
		this.product_id = product_id;
	}
	public String getProduct_name() {
		return product_name;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}
	public Double getProduct_price() {
		return product_price;
	}
	public void setProduct_price(Double product_price) {
		this.product_price = product_price;
	}
	
	public Products(Integer product_id, String product_name, Double product_price) {
		super();
		this.product_id = product_id;
		this.product_name = product_name;
		this.product_price = product_price;
	}
	@Override
	public String toString() {
		return "Products [product_id=" + product_id + ", product_name=" + product_name + ", product_price="
				+ product_price + "]";
	}
	@Override
	public int compareTo(Products o) {
		// TODO Auto-generated method stub
		return this.product_id - o.product_id;
	}
	
}
