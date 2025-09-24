package com.example.Product_management_system;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.Product_management_system.model.Product;
import com.example.Product_management_system.service.ProductService;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        
        ProductService productService = context.getBean("productService", ProductService.class);
       
//        Product TV = new Product(2, "TV", 50000.00);
//        productService.addProduct(TV);
        
        Product found = productService.getProduct(1);
        System.out.println("Product found: " + found);
        
        List<Product> allProducts = productService.getAllProducts();
        System.out.println("Total products: " + allProducts);
        
        found.setPrice(75000);
        productService.updateProduct(found);
        System.out.println(found);
        
        productService.deleteProduct(1);
    }
}
