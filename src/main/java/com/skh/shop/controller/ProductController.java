package com.skh.shop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import com.skh.shop.service.ProductService;

import com.skh.shop.entity.Product;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class ProductController {

	@Autowired
	private ProductService productService;
	@GetMapping("/products")
	public List<Product> getAllProducts() {
	    return productService.getAllProducts();
	}
	@GetMapping("/products/{id}")
	    public Product getProductById(@PathVariable Long id) {
	        return productService.getProductById(id);
	}
	@PostMapping("/products")
	public Product addProduct(@RequestBody Product product) {
	    return productService.addProduct(product);
	}
	@DeleteMapping("/products/{id}")
	public String deleteProduct(@PathVariable Long id) {
	    productService.deleteProduct(id);
	    return "Product Deleted Successfully";
	}
	@PutMapping("/products/{id}")
	public Product updateProduct(@PathVariable Long id,
	                             @RequestBody Product product) {
	    return productService.updateProduct(id, product);
	}
}