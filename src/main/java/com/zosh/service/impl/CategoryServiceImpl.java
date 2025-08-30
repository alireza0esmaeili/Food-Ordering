package com.zosh.service.impl;

import com.zosh.entity.Category;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.CategoryRepository;
import com.zosh.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category create(String name) {

        Category category = new Category();
        category.setName(name);
        Category saved = categoryRepository.save(category);
        return saved;
    }

    @Override
    public Category findById(Long categoryId) {

        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new NotFoundException("category not found"));
        return category;
    }

    @Override
    public List<Category> findByRestaurantId(Long restaurantId) {

        return categoryRepository.findByRestaurant_Id(restaurantId);
    }
}
