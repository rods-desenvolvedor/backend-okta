package com.okta.backend.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.okta.backend.entity.Product;
import com.okta.backend.entity.enums.Gender;

public interface ProductRepository extends JpaRepository<Product, Long>{

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByGender(Gender gender);

    List<Product> findBySize(String size);

    List<Product> findByPriceBetween(BigDecimal min, BigDecimal max);
    
}
