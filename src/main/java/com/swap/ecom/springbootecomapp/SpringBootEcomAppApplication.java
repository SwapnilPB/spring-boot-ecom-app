package com.swap.ecom.springbootecomapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.swap.ecom.springbootecomapp.model.Product;
import com.swap.ecom.springbootecomapp.service.ProductService;

@SpringBootApplication
public class SpringBootEcomAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootEcomAppApplication.class, args);
	}

	
	@Bean
	CommandLineRunner runner(ProductService productService) {
		return args->{
			productService.saveProduct(new Product(1L,"TV Set", 300.00, "http://placehold.it/200x100"));
			productService.saveProduct(new Product(2L,"Laptop", 900.00, "http://placehold.it/200x100"));
			productService.saveProduct(new Product(3L,"Phone", 100.00, "http://placehold.it/200x100"));
			productService.saveProduct(new Product(4L,"Game", 200.00, "http://placehold.it/200x100"));
			productService.saveProduct(new Product(5L,"Sofa", 3000.00, "http://placehold.it/200x100"));
			productService.saveProduct(new Product(6L,"Watch", 30.00, "http://placehold.it/200x100"));
			productService.saveProduct(new Product(7L,"Glass", 100.00, "http://placehold.it/200x100"));
		};
		
	}
}
