package com.example.Product_management_system.dao;

import java.util.List;

import com.example.Product_management_system.model.Product;

public interface ProductDAO {

	void save(Product p);
	Product findbyId(int id);
	List<Product> findAll();
	void update(Product p);
	void delete(int id);
	
}
