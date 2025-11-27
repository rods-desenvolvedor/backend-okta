package com.okta.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.okta.backend.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{
    
}
