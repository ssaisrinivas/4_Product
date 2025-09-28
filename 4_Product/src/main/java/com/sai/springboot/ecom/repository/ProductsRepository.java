package com.sai.springboot.ecom.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sai.springboot.ecom.entity.Products;

public interface ProductsRepository extends JpaRepository<Products, Long> {

	@Query("select p from products_table p where p.active=true and p.stockQuantity > 0 and lower(p.name) like lower(concat('%', :keyword,'%'))")
	public List<Products> searchProducts(@Param("keyword") String keyword);

	public List<Products> findByActiveTrue();

	public Optional<Products> findByIdAndActiveTrue(long id);

}
