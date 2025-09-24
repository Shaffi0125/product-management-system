package com.example.Product_management_system.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.example.Product_management_system.model.Product;

public class ProductDAOImpl implements ProductDAO {
	private SessionFactory sessionFactory;
	
	public ProductDAOImpl(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}
	
	@Override
	public void save(Product p) {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		try {
			session.persist(p);
			transaction.commit();
			System.out.println("Product saved: " + p.getName());
		}
		catch(Exception e) {
			transaction.rollback();
			throw e;
		}
		finally {
			session.close();
		}
	}
	
	@Override
	public Product findbyId(int id) {
		Session session = sessionFactory.openSession();
		try {
			Product p = session.find(Product.class, id);
			return p;
		}
		finally {
			session.close();
		}
	}
	
	@Override
	public List<Product> findAll(){
		Session session = sessionFactory.openSession();
		try {
			List<Product> products = session.createQuery("from Product", Product.class).list();
			return products;
		}
		finally {
			session.close();
		}
	}
	
	@Override
	public void update(Product p) {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		try {
			session.merge(p);
			transaction.commit();
			System.out.println("Product updated: " + p.getName());
		}
		catch(Exception e) {
			transaction.rollback();
			throw e;
		}
		finally {
			session.close();
		}
	}
	
	@Override
	public void delete(int id) {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		try {
			Product p = session.find(Product.class, id);
			if(p != null) {
				session.remove(p);
				System.out.println("Product deleted: " + p.getName());
			}
			transaction.commit();
		}
		catch(Exception e) {
			transaction.commit();
			throw e;
		}
		finally {
			session.close();
		}
	}
	
}
