package com.sai.springboot.ecom.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sai.springboot.ecom.dto.ProductsRequest;
import com.sai.springboot.ecom.dto.ProductsResponse;
import com.sai.springboot.ecom.service.ProductsService;

@RestController
@RequestMapping("/api/products")
public class ProductsController {

	@Autowired
	private ProductsService productsService;
	
	
	@GetMapping("/simulate")
	public ResponseEntity<String> simulateFailure(@RequestParam(defaultValue ="false" )boolean fail){
		
		if(fail) {
			
			throw new RuntimeException ("Simulate Failure For Testing");
		}
		return ResponseEntity.ok("Product Service is Ok");
	}


	@PostMapping("/")
	public ResponseEntity<ProductsResponse> saveProducts(@RequestHeader("X-User-Id") String userId, @RequestBody ProductsRequest productsRequest) {

		return productsService.saveProducts(userId,productsRequest).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());

	}

	@GetMapping("/")
	public ResponseEntity<List<ProductsResponse>> getAllProducts() {

		return productsService.getAllProducts().map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProductsResponse> getProductById(@PathVariable long id) {

		return productsService.getProductById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProductsResponse> updateProduct(@RequestHeader("X-User-Id") String userId,@RequestBody ProductsRequest productsRequest,
			@PathVariable long id) {

		return productsService.updateProduct(userId,productsRequest, id).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProduct(@RequestHeader("X-User-Id") String userId,@PathVariable long id) {

		/*
		 * return productsService.deleteProduct(id).map(ResponseEntity::ok).orElse(
		 * ResponseEntity.notFound().build());
		 */

		boolean deleted = productsService.deleteProduct(userId,id);

		if (deleted) {
			String responseBody = "Product Record Successfully Deleted !!!";
			return new ResponseEntity<>(responseBody, HttpStatus.OK); // 204 No Content for successful deletion

		} else {
			String responseBody = "Product Record Not found in the Data base !!!";
			return new ResponseEntity<>(responseBody, HttpStatus.NOT_FOUND); // 404 Not Found if resource not found
		}

	}

	@GetMapping("/search")
	public ResponseEntity<List<ProductsResponse>> searchProduct( @RequestParam(value = "keyword", required = true) String keyWord) {

		return productsService.searchProducts(keyWord).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	
	@GetMapping("/searchBy/{id}")
	public  ResponseEntity<ProductsResponse> searchProductById(@PathVariable long id) {

		return productsService.searchProductById(id).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
}
