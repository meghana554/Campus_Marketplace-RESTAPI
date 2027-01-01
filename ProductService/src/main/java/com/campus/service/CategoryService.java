package com.campus.service;

import java.util.List;
import com.campus.dto.CategoryDto;
import com.campus.request.CategoryRequest;

public interface CategoryService {

    CategoryDto addCategory(CategoryRequest request);

    List<CategoryDto> getAllCategories();

    CategoryDto getCategoryById(Integer categoryId);

    CategoryDto updateCategory(Integer categoryId, CategoryRequest request);

    void deleteCategory(Integer categoryId);
}