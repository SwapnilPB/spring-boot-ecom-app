package com.swap.ecom.springbootecomapp.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swap.ecom.springbootecomapp.model.Order;
import com.swap.ecom.springbootecomapp.repo.OrderRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

	@Autowired
	public OrderRepository repo;

	@Override
	public Iterable<Order> getAllOrders() {
		return repo.findAll();
	}

	@Override
	public Order create(Order order) {
		order.setDateCreated(LocalDate.now());
		return repo.save(order);
	}

	@Override
	public void update(Order order) {
		repo.save(order);

	}

}
