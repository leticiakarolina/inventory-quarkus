package com.leticiacsdl.mapper;

import com.leticiacsdl.dto.ProductRequestDTO;
import com.leticiacsdl.dto.ProductResponseDTO;
import com.leticiacsdl.entity.Product;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductMapper {
	
	public Product toEntity(ProductRequestDTO dto) {
		Product product = new Product();
	    
	    product.setName(dto.name());
	    product.setSku(dto.sku());
	    product.setPrice(dto.price());
	    product.setQuantity(dto.quantity());

	    return product;
	}

	public ProductResponseDTO toResponse(Product product) {
		return new ProductResponseDTO(
				product.getId(),
	            product.getName(),
	            product.getSku(),
	            product.getPrice(),
	            product.getQuantity()
	        );
	}

}
