package com.leticiacsdl.dto;

import java.math.BigDecimal;

public record ProductResponseDTO(
	Long id,
	String name,
	String sku,
	BigDecimal price,
	Integer quantity) {

}
