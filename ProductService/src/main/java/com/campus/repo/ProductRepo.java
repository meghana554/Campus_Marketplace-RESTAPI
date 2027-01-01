package com.campus.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campus.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Integer> {

    List<Product> findBySellerId(Integer sellerId);

    List<Product> findByCategoryCategoryId(Integer categoryId);

    List<Product> findByAvailableTrue();
}
