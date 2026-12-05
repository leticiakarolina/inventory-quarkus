package com.leticiacsdl.service;

import java.util.List;

import com.leticiacsdl.entity.Product;
import com.leticiacsdl.repository.ProductRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

@ApplicationScoped
public class ProductServiceImpl implements ProductService {
	
	@Inject
	private ProductRepository repository;

	@Override
	@Transactional
	public Product create(Product product) {
		repository.findBySku(product.getSku())
			.ifPresent(prod -> {
				throw new IllegalArgumentException("Product already registered");
			});
		
		repository.persist(product);
		return product;
		
	}

	@Override
	public List<Product> findAll() {
		return repository.findAll().list();
	}

	@Override
	public Product findById(Long id) {
		return repository.findByid(id).orElseThrow(() -> new NotFoundException("Product not found with id: " + id));
	}

	@Override
	public Product findBySku(String sku) {
		return repository.findBySku(sku).orElseThrow(() -> new NotFoundException("Product not found with sku: " + sku));
	}

	@Override
	@Transactional
	public Product update(Long id, Product request) {
		Product product = repository.findBySku(request.getSku()).orElseThrow(() -> new NotFoundException("Product not found with sku: " + request.getSku()));
			
		product.setName(request.getName());
		product.setPrice(request.getPrice());
		product.setQuantity(request.getQuantity());
		product.setSku(request.getSku());
		
		return product;
	}

	@Override
	@Transactional
	public void delete(Long id) {
		Product product = findById(id);
		repository.delete(product);
	}

}
