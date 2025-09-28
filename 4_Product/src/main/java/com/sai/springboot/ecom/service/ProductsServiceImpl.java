package com.sai.springboot.ecom.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sai.springboot.ecom.clients.UserServiceClient;
import com.sai.springboot.ecom.dto.ProductsRequest;
import com.sai.springboot.ecom.dto.ProductsResponse;
import com.sai.springboot.ecom.dto.UserResponse;
import com.sai.springboot.ecom.entity.Products;
import com.sai.springboot.ecom.repository.ProductsRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class ProductsServiceImpl implements ProductsService {

	@Autowired
	private ProductsRepository productsRepository;

	@Autowired
	private UserServiceClient userServiceClient;

	private UserResponse userResponse;

	// post/save
	@CircuitBreaker(name = "productService")
	public Optional<ProductsResponse> saveProducts(String userId, ProductsRequest productsRequest) {

		// Validate the user present and should be Admin

		userResponse = userServiceClient.getUserDetails(userId);

		if (userResponse == null) {
			return Optional.empty();
		}

		if (userResponse.getUserRole().toString().equals("CUSTOMER")) {
			return Optional.empty();
		}

		Products product = new Products();
		updateProductsFromRequest(product, productsRequest);
		return Optional.ofNullable(productsRepository.save(product)).map(this::mapToResponse);
	}

	// getAll
	public Optional<List<ProductsResponse>> getAllProducts() {

		return Optional.of(
				productsRepository.findByActiveTrue().stream().map(this::mapToResponse).collect(Collectors.toList()));
	}

	// getByid
	public Optional<ProductsResponse> getProductById(long id) {

		return productsRepository.findById(id).map(this::mapToResponse);
	}

	// update
	@CircuitBreaker(name = "productService")
	public Optional<ProductsResponse> updateProduct(String userId, ProductsRequest productsRequest, long id) {

		// Validate the user present and should be Admin

		userResponse = userServiceClient.getUserDetails(userId);

		if (userResponse == null) {
			return Optional.empty();
		}

		if (userResponse.getUserRole().toString().equals("CUSTOMER")) {
			return Optional.empty();
		}

		return productsRepository.findById(id).map(prod -> {

			updateProductsFromRequest(prod, productsRequest);
			return productsRepository.save(prod);

		}).map(this::mapToResponse);
	}

	// delete
	@CircuitBreaker(name = "productService")
	public boolean deleteProduct(String userId, long id) {

		// Validate the user present and should be Admin

		userResponse = userServiceClient.getUserDetails(userId);

		if (userResponse == null) {
			return false;
		}

		if (userResponse.getUserRole().toString().equals("CUSTOMER")) {
			return false;
		}
		try {
			Products dbProducts = productsRepository.findById(id).get();
			if (dbProducts != null) {
				productsRepository.delete(dbProducts);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

		return true;
	}

	// search by id
	@Override
	public Optional<ProductsResponse> searchProductById(long id) {

		return productsRepository.findByIdAndActiveTrue(id).map(this::mapToResponse);
	}

	// search
	public Optional<List<ProductsResponse>> searchProducts(String keyWord) {

		return Optional.ofNullable(productsRepository.searchProducts(keyWord).stream().map(this::mapToResponse)
				.collect(Collectors.toList()));
	}

	private ProductsResponse mapToResponse(Products products) {

		ProductsResponse response = new ProductsResponse();

		response.setId(products.getId());
		response.setName(products.getName());
		response.setDescription(products.getDescription());
		response.setPrice(products.getPrice());
		response.setCategory(products.getCategory());
		response.setImageUrl(products.getImageUrl());
		response.setStockQuantity(products.getStockQuantity());
		response.setActive(products.isActive());

		return response;
	}

	private void updateProductsFromRequest(Products products, ProductsRequest request) {

		products.setName(request.getName());
		products.setDescription(request.getDescription());
		products.setPrice(request.getPrice());
		products.setCategory(request.getCategory());
		products.setImageUrl(request.getImageUrl());
		products.setActive(request.isActive());
		products.setStockQuantity(request.getStockQuantity());
	}

}
