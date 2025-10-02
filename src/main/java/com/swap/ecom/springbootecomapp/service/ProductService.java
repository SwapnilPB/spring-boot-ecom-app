package com.swap.ecom.springbootecomapp.service;

import com.swap.ecom.springbootecomapp.model.Product;

public interface ProductService {

	public Iterable<Product> getAllProducts();
	
	public Product getProduct(Long id);
	
	public Product saveProduct(Product product);
	
}
