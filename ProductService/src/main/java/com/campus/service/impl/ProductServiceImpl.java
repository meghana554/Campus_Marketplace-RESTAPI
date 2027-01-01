package com.campus.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.campus.dto.ProductDto;
import com.campus.entity.Category;
import com.campus.entity.Product;
import com.campus.exception.AppException;
import com.campus.repo.CategoryRepo;
import com.campus.repo.ProductRepo;
import com.campus.request.ProductRequest;
import com.campus.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CategoryRepo categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ProductDto addProduct(ProductRequest request, Integer categoryId, Integer sellerId) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException("Category not found", HttpStatus.NOT_FOUND));

        Product product = modelMapper.map(request, Product.class);

        product.setCategory(category);
        product.setSellerId(sellerId);
        product.setAvailable(product.getQuantity() > 0);

        Product savedProduct = productRepo.save(product);

        return modelMapper.map(savedProduct, ProductDto.class);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepo.findAll().stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .toList();
    }

    @Override
    public ProductDto getProductById(Integer productId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new AppException("Product not found", HttpStatus.NOT_FOUND));

        return modelMapper.map(product, ProductDto.class);
    }

    @Override
    public List<ProductDto> getProductsBySeller(Integer sellerId) {
        return productRepo.findBySellerId(sellerId).stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .toList();
    }

    @Override
    public List<ProductDto> getProductsByCategory(Integer categoryId) {
        return productRepo.findByCategoryCategoryId(categoryId).stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .toList();
    }

    @Override
    public ProductDto updateProduct(Integer productId, ProductRequest request, Integer categoryId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new AppException("Product not found", HttpStatus.NOT_FOUND));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException("Category not found", HttpStatus.NOT_FOUND));

        product.setProductName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(category);
        product.setAvailable(request.getQuantity() > 0);

        Product updatedProduct = productRepo.save(product);

        return modelMapper.map(updatedProduct, ProductDto.class);
    }

    @Override
    public void deleteProduct(Integer productId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new AppException("Product not found", HttpStatus.NOT_FOUND));

        productRepo.delete(product);
    }
}