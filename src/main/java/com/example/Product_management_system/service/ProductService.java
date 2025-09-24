package com.example.Product_management_system.service;

import java.util.List;

import com.example.Product_management_system.model.Product;

public interface ProductService {
	void addProduct(Product p);
	Product getProduct(int id);
	List<Product> getAllProducts();
	void updateProduct(Product p);
	void deleteProduct(int id);
}
