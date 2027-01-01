package com.campus.controller;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.campus.dto.ProductDto;
import com.campus.request.ProductRequest;
import com.campus.response.ApiResponse;
import com.campus.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(
            @Valid @RequestBody ProductRequest request,
            @RequestParam Integer categoryId,
            @RequestParam Integer sellerId) {

        ProductDto dto = productService.addProduct(request, categoryId, sellerId);

        ApiResponse<ProductDto> resp = new ApiResponse<>(
                "product added successfully", dto, HttpStatus.CREATED);

        return new ResponseEntity<>(resp, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllProducts() {

        List<ProductDto> dtoList = productService.getAllProducts();

        ApiResponse<List<ProductDto>> resp = new ApiResponse<>(
                "products retrieved successfully", dtoList, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<?> getProductById(@PathVariable Integer productId) {

        ProductDto dto = productService.getProductById(productId);

        ApiResponse<ProductDto> resp = new ApiResponse<>(
                "product retrieved successfully", dto, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<?> getProductsBySeller(@PathVariable Integer sellerId) {

        List<ProductDto> dtoList = productService.getProductsBySeller(sellerId);

        ApiResponse<List<ProductDto>> resp = new ApiResponse<>(
                "seller products retrieved successfully", dtoList, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable Integer categoryId) {

        List<ProductDto> dtoList = productService.getProductsByCategory(categoryId);

        ApiResponse<List<ProductDto>> resp = new ApiResponse<>(
                "category products retrieved successfully", dtoList, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Integer productId,
            @Valid @RequestBody ProductRequest request,
            @RequestParam Integer categoryId) {

        ProductDto dto = productService.updateProduct(productId, request, categoryId);

        ApiResponse<ProductDto> resp = new ApiResponse<>(
                "product updated successfully", dto, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer productId) {

        productService.deleteProduct(productId);

        ApiResponse<String> resp = new ApiResponse<>(
                "product deleted successfully", null, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }
}