package com.example.Product_management_system.service;

import java.util.List;

import com.example.Product_management_system.dao.ProductDAO;
import com.example.Product_management_system.model.Product;

public class ProductServiceImpl implements ProductService {
	
	private ProductDAO productDAO;
	
	public ProductServiceImpl(ProductDAO productDAO) {
		this.productDAO = productDAO;
	}
	
	@Override
	public void addProduct(Product p) {
		if(p.getName() == null || p.getName().trim().isEmpty()) {
			throw new IllegalArgumentException("Product name cannot be empty");
		}
		
		if(p.getPrice() <= 0) {
			throw new IllegalArgumentException("Product price must be positive");
		}
		
		productDAO.save(p);
	}
	
	@Override
	public Product getProduct(int id) {
		if(id<=0) {
			throw new IllegalArgumentException("Product id must be positive");
		}
		return productDAO.findbyId(id);
	}
	
	@Override
	public List<Product> getAllProducts(){
		return productDAO.findAll();
	}
	
	@Override
	public void updateProduct(Product p) {
		if(p.getName() == null || p.getName().trim().isEmpty()) {
			throw new IllegalArgumentException("Product name cannot be empty");
		}
		
		if(p.getPrice() <= 0) {
			throw new IllegalArgumentException("Product price must be positive");
		}
		
		productDAO.update(p);
	}
	
	@Override
	public void deleteProduct(int id) {
		if(id<=0) {
			throw new IllegalArgumentException("Product id must be positive");
		}
		productDAO.delete(id);
	}
	
}
