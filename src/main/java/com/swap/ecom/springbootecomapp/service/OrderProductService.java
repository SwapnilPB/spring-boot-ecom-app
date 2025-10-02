package com.swap.ecom.springbootecomapp.service;

import org.springframework.validation.annotation.Validated;

import com.swap.ecom.springbootecomapp.model.OrderProduct;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Validated
public interface OrderProductService {
	OrderProduct create(@NotNull(message = "The product of order can not null.") @Valid OrderProduct orderProduct);
}
