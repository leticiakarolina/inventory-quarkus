package com.leticiacsdl.controller;

import java.util.List;

import com.leticiacsdl.dto.ProductRequestDTO;
import com.leticiacsdl.dto.ProductResponseDTO;
import com.leticiacsdl.entity.Product;
import com.leticiacsdl.mapper.ProductMapper;
import com.leticiacsdl.service.ProductService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {
	
	@Inject
	public ProductService productService;
	
	@Inject
	public ProductMapper mapper;
	
	@POST
	@Path("/")
	public Response createProduct(@Valid ProductRequestDTO productRequest) {
		Product product = mapper.toEntity(productRequest);
		productService.create(product);
		return Response.status(Response.Status.CREATED)
				.entity(product)
				.build();
	}
	
	@GET
    @Path("/{id}")
	public Response getProductById(@PathParam("id") Long id) {
		ProductResponseDTO product = mapper.toResponse(productService.findById(id));
		return Response.status(Response.Status.OK)
	            .entity(product)
	            .build();
		
	}
	
	@GET
	public Response getAllProducts() {
		List<ProductResponseDTO> products = productService.findAll()
				.stream().map(product -> mapper.toResponse(product)).toList();
		return Response.status(Response.Status.OK)
				.entity(products)
				.build();
	}
	
	@PATCH
	@Path("/{id}")
	public Response updateProduct(@PathParam("id") Long id, @Valid ProductRequestDTO request) {
		ProductResponseDTO product = mapper.toResponse(productService.update(id, 
				mapper.toEntity(request)));
		return Response.status(Response.Status.OK)
				.entity(product)
				.build();
	}
	
	@DELETE
	@Path("/{id}")
	public Response deleteProduct(@PathParam("id") Long id) {
		productService.delete(id);
		return Response.status(Response.Status.OK)
				.entity("The product was deleted with success")
				.build();
	}

}
