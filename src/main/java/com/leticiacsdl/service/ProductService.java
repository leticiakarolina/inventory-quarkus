package com.leticiacsdl.service;

import java.util.List;

import com.leticiacsdl.entity.Product;

public interface ProductService {
	Product create(Product request);

    List<Product> findAll();

    Product findById(Long id);
    
    Product findBySku(String sku);

    Product update(Long id, Product request);

    void delete(Long id);
}
