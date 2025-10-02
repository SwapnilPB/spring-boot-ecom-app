package com.swap.ecom.springbootecomapp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.swap.ecom.springbootecomapp.dto.OrderProductDto;
import com.swap.ecom.springbootecomapp.exception.ResourceNotFoundException;
import com.swap.ecom.springbootecomapp.model.Order;
import com.swap.ecom.springbootecomapp.model.OrderProduct;
import com.swap.ecom.springbootecomapp.model.OrderStatus;
import com.swap.ecom.springbootecomapp.service.OrderProductService;
import com.swap.ecom.springbootecomapp.service.OrderService;
import com.swap.ecom.springbootecomapp.service.ProductService;

@RestController
@RequestMapping("/api/order")
public class OrderController {

	@Autowired
	private ProductService productService;

	@Autowired
	private OrderService orderService;

	@Autowired
	private OrderProductService orderProductService;

	@PostMapping(value = { "", "/" })
	public ResponseEntity<Order> create(@RequestBody OrderForm form) {
		System.out.println("form ****** "+form.getProductOrders());
		List<OrderProductDto> formDto = form.getProductOrders();
		validateProductExistence(formDto);

		Order order = new Order();
		order.setStatus(OrderStatus.PAID.name());
		order = orderService.create(order);

		List<OrderProduct> orderProducts = new ArrayList<OrderProduct>();

		for (OrderProductDto dto : formDto) {

			orderProducts.add(orderProductService.create(
					new OrderProduct(order, productService.getProduct(dto.getProduct().getId()), dto.getQuantity())));
		}

		order.setOrderProducts(orderProducts);

		orderService.update(order);

		String uri = ServletUriComponentsBuilder.fromCurrentServletMapping().path("/order/{id}")
				.buildAndExpand(order.getId()).toString();

		HttpHeaders headers = new HttpHeaders();
		headers.add("Location", uri);

		return new ResponseEntity<>(order, headers, HttpStatus.CREATED);

	}

	private void validateProductExistence(List<OrderProductDto> orderProducts) {
		List<OrderProductDto> list = orderProducts.stream()
				.filter(op -> Objects.isNull(productService.getProduct(op.getProduct().getId())))
				.collect(Collectors.toList());

		if (!CollectionUtils.isEmpty(list)) {
			new ResourceNotFoundException("Product not found");
		}

	}

	public static class OrderForm {

		private List<OrderProductDto> productOrders;

		public List<OrderProductDto> getProductOrders() {
			return productOrders;
		}

		public void setProductOrders(List<OrderProductDto> productOrders) {
			this.productOrders = productOrders;
		}

	}

}
