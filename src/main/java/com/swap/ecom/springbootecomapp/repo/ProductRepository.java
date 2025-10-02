package com.swap.ecom.springbootecomapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swap.ecom.springbootecomapp.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
