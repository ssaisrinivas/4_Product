package com.sai.springboot.ecom.service;

import java.util.List;
import java.util.Optional;

import com.sai.springboot.ecom.dto.ProductsRequest;
import com.sai.springboot.ecom.dto.ProductsResponse;


public interface ProductsService {	

	public Optional<ProductsResponse> saveProducts(String userId,ProductsRequest productsRequest) ;
	public Optional<List<ProductsResponse>> getAllProducts();
	public Optional<ProductsResponse> getProductById(long id); 
	public Optional<ProductsResponse> updateProduct(String userId,ProductsRequest productsRequest, long id); 
	public boolean deleteProduct(String userId,long id); 
	public Optional<List<ProductsResponse>> searchProducts(String keyWord);
	public Optional<ProductsResponse> searchProductById(long id); 
	
}
