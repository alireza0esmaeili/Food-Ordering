package com.zosh.service;

import com.zosh.entity.Category;

import java.util.List;

public interface CategoryService {

    Category create(String name);

    Category findById(Long categoryId);

    List<Category> findByRestaurantId(Long restaurantId);
}
