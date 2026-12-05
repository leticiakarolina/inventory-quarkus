package com.leticiacsdl.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductRequestDTO(
		
	@NotBlank(message = "Product name is required")
	@Size(max = 120)
	String name,

	@NotBlank
	@Size(max = 50)
	String sku,

	@NotNull(message = "Price is required")
    @DecimalMin(value = "0.00", inclusive = false)
	BigDecimal price,

    @NotNull(message = "Quantity is required")
    @Min(value = 0)
	Integer quantity) {
}
