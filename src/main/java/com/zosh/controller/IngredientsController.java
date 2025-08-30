package com.zosh.controller;

import com.zosh.dto.IngredientsCategoryRequest;
import com.zosh.dto.IngredientsItemRequest;
import com.zosh.entity.IngredientsCategory;
import com.zosh.entity.IngredientsItem;
import com.zosh.service.IngredientsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ingredients")
public class IngredientsController {


    @Autowired
    private IngredientsService ingredientsService;

    @PostMapping("/create-ingredients-category")
    public ResponseEntity<IngredientsCategory> createIngredientsCategory(@RequestBody IngredientsCategoryRequest request){

        IngredientsCategory category = ingredientsService.createIngredientsCategory(request);
        return ResponseEntity.ok(category);
    }


    @GetMapping("/{categoryId}")
    public ResponseEntity<IngredientsCategory> createIngredientsCategory(@PathVariable Long categoryId){

        IngredientsCategory category = ingredientsService.findIngredientsCategoryById(categoryId);
        return ResponseEntity.ok(category);
    }


    @GetMapping("/category/{restaurantId}")
    public ResponseEntity<List<IngredientsCategory>> findIngredientsCategoryByRestaurantId(@PathVariable Long restaurantId){

        List<IngredientsCategory> categories = ingredientsService.findIngredientsCategoryByRestaurantId(restaurantId);
        return ResponseEntity.ok(categories);
    }

    @PostMapping("/create-ingredients-item")
    public ResponseEntity<IngredientsItem> createIngredientsItem(@RequestBody IngredientsItemRequest request){

        IngredientsItem item = ingredientsService.createIngredientsItem(request);
        return ResponseEntity.ok(item);
    }

    @PostMapping("/item/{restaurantId}")
    public ResponseEntity<List<IngredientsItem>> findIngredientsItemByRestaurantId(@PathVariable Long restaurantId){

        List<IngredientsItem> items = ingredientsService.findRestaurantIngredients(restaurantId);
        return ResponseEntity.ok(items);
    }

    @PostMapping("/updatestock/{itemId}")
    public ResponseEntity<IngredientsItem> updateStock(@PathVariable Long itemId){

        IngredientsItem item = ingredientsService.updateStock(itemId);
        return ResponseEntity.ok(item);
    }


}
