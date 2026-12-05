package com.leticiacsdl.repository;

import java.util.Optional;

import com.leticiacsdl.entity.Product;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<Product> {
	
	public Optional<Product> findBySku(String sku) {
        return find("sku", sku).firstResultOptional();
    }
	
	public Optional<Product> findByid(Long id) {
		return findByIdOptional(id);
	}
	
}
