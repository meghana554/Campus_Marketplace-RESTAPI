package com.campus.service;

import java.util.List;

import com.campus.dto.ProductDto;
import com.campus.request.ProductRequest;

public interface ProductService {

    ProductDto addProduct(ProductRequest request, Integer categoryId, Integer sellerId);

    List<ProductDto> getAllProducts();

    ProductDto getProductById(Integer productId);

    List<ProductDto> getProductsBySeller(Integer sellerId);

    List<ProductDto> getProductsByCategory(Integer categoryId);

    ProductDto updateProduct(Integer productId, ProductRequest request, Integer categoryId);

    void deleteProduct(Integer productId);
}