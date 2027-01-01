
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
import org.springframework.web.bind.annotation.RestController;

import com.campus.dto.CategoryDto;
import com.campus.request.CategoryRequest;
import com.campus.response.ApiResponse;
import com.campus.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService cservice;

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@Valid @RequestBody CategoryRequest req) {

        CategoryDto dto = cservice.addCategory(req);

        ApiResponse<CategoryDto> resp = new ApiResponse<>(
                "category added successfully", dto, HttpStatus.CREATED);

        return new ResponseEntity<>(resp, HttpStatus.CREATED);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<?> getCategoryById(@PathVariable Integer categoryId) {

        CategoryDto dto = cservice.getCategoryById(categoryId);

        ApiResponse<CategoryDto> resp = new ApiResponse<>(
                "category retrieved successfully", dto, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAllCategories() {

        List<CategoryDto> dtoList = cservice.getAllCategories();

        ApiResponse<List<CategoryDto>> resp = new ApiResponse<>(
                "categories retrieved successfully", dtoList, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<?> updateCategory(
            @PathVariable Integer categoryId,
            @Valid @RequestBody CategoryRequest req) {

        CategoryDto dto = cservice.updateCategory(categoryId, req);

        ApiResponse<CategoryDto> resp = new ApiResponse<>(
                "category updated successfully", dto, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer categoryId) {

        cservice.deleteCategory(categoryId);

        ApiResponse<String> resp = new ApiResponse<>(
                "category deleted successfully", null, HttpStatus.OK);

        return new ResponseEntity<>(resp, HttpStatus.OK);
    }
}
