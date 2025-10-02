package com.swap.ecom.springbootecomapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swap.ecom.springbootecomapp.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
