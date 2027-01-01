package com.campus.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.campus.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

    boolean existsByCategoryName(String categoryName);

}