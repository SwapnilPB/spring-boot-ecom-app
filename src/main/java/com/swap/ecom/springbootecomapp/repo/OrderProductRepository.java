package com.swap.ecom.springbootecomapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swap.ecom.springbootecomapp.model.OrderProduct;

public interface OrderProductRepository extends JpaRepository<OrderProduct, Long> {

}
