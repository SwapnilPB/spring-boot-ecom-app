package com.swap.ecom.springbootecomapp.dto;

import com.swap.ecom.springbootecomapp.model.Product;

public class OrderProductDto {

	private Product product;

	private Integer quantity;

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}
