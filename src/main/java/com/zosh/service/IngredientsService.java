package com.zosh.service;

import com.zosh.dto.IngredientsCategoryRequest;
import com.zosh.dto.IngredientsItemRequest;
import com.zosh.entity.IngredientsCategory;
import com.zosh.entity.IngredientsItem;

import java.util.List;

public interface IngredientsService {

    IngredientsCategory createIngredientsCategory(IngredientsCategoryRequest request);

    IngredientsCategory findIngredientsCategoryById(Long id);

    List<IngredientsCategory> findIngredientsCategoryByRestaurantId(Long restaurantId);

    IngredientsItem createIngredientsItem(IngredientsItemRequest request);

    List<IngredientsItem> findRestaurantIngredients(Long restaurantId);

    IngredientsItem updateStock(Long id);

    IngredientsItem findIngredientsItemById(Long id);

}
