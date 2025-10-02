package com.swap.ecom.springbootecomapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swap.ecom.springbootecomapp.model.Product;
import com.swap.ecom.springbootecomapp.service.ProductService;

import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping(value = "api/products")
public class ProductController {

	@Autowired
	private ProductService service;

	@GetMapping(value = { "", "/" })
	public @NotNull Iterable<Product> getProducts() {
		return service.getAllProducts();
	}
	
	
	/*
	 * @GetMapping("/{id}") public @NotNull Product
	 * getProductById(@PathVariable("id") Long id) { return service.getProduct(id);
	 * }
	 * 
	 * @PostMapping("/save") public Product saveProduct(@RequestBody Product
	 * product) { return service.saveProduct(product); }
	 */

	
}
