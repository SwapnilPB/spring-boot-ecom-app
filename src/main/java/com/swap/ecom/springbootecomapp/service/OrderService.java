package com.swap.ecom.springbootecomapp.service;

import com.swap.ecom.springbootecomapp.model.Order;

public interface OrderService {
	
	public Iterable<Order> getAllOrders();
	
	public Order create(Order order);
	
	public void update(Order order);

}
