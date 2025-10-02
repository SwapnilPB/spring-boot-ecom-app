package com.swap.ecom.springbootecomapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swap.ecom.springbootecomapp.model.OrderProduct;
import com.swap.ecom.springbootecomapp.repo.OrderProductRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Service
@Transactional
public class OrderProductServiceImpl implements OrderProductService {

	@Autowired
	private OrderProductRepository orderProductRepository;

	@Override
	public OrderProduct create(
			@NotNull(message = "The product of order can not null.") @Valid OrderProduct orderProduct) {

		return orderProductRepository.save(orderProduct);
	}

}
