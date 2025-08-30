package com.zosh.controller;


import com.zosh.entity.Category;
import com.zosh.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;


    @PostMapping("/create")
    public ResponseEntity<Category> create(@RequestParam String name){

        Category category = categoryService.create(name);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<Category> findById(@PathVariable Long categoryId){

        Category category = categoryService.findById(categoryId);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<List<Category>> findByRestaurantId(@PathVariable Long restaurantId){

        List<Category> category = categoryService.findByRestaurantId(restaurantId);
        return ResponseEntity.ok(category);
    }

}
