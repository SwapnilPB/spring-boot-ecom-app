package com.swap.ecom.springbootecomapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swap.ecom.springbootecomapp.exception.ResourceNotFoundException;
import com.swap.ecom.springbootecomapp.model.Product;
import com.swap.ecom.springbootecomapp.repo.ProductRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository repo;

	@Override
	public Iterable<Product> getAllProducts() {
		return repo.findAll();
	}

	@Override
	public Product getProduct(Long id) {
		return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
	}

	@Override
	public Product saveProduct(Product product) {
		return repo.save(product);
	}

}
