package com.zosh.service.impl;


import com.zosh.dto.IngredientsCategoryRequest;
import com.zosh.dto.IngredientsItemRequest;
import com.zosh.entity.Category;
import com.zosh.entity.IngredientsCategory;
import com.zosh.entity.IngredientsItem;
import com.zosh.entity.Restaurant;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.IngredientsCategoryRepository;
import com.zosh.repository.IngredientsItemRepository;
import com.zosh.service.IngredientsService;
import com.zosh.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredientsServiceImpl implements IngredientsService {

    @Autowired
    private IngredientsCategoryRepository ingredientsCategoryRepository;

    @Autowired
    private IngredientsItemRepository ingredientsItemRepository;

    @Autowired
    private RestaurantService restaurantService;


    @Override
    public IngredientsCategory createIngredientsCategory(IngredientsCategoryRequest request) {

        Restaurant restaurant = restaurantService.findById(request.getRestaurantId());
        IngredientsCategory category = new IngredientsCategory();
        category.setName(request.getName());
        category.setRestaurant(restaurant);

        IngredientsCategory saved = ingredientsCategoryRepository.save(category);

        return saved;
    }

    @Override
    public IngredientsCategory findIngredientsCategoryById(Long id) {

        IngredientsCategory category = ingredientsCategoryRepository.findById(id).orElseThrow(() -> new NotFoundException("ingredients category not found"));
        return category;
    }

    @Override
    public List<IngredientsCategory> findIngredientsCategoryByRestaurantId(Long restaurantId) {

        List<IngredientsCategory> categories = ingredientsCategoryRepository.findByRestaurant_Id(restaurantId);
        return categories;
    }

    @Override
    public IngredientsItem createIngredientsItem(IngredientsItemRequest request) {

        Restaurant restaurant = restaurantService.findById(request.getRestaurantId());
        IngredientsCategory category = findIngredientsCategoryById(request.getCategoryId());
        IngredientsItem item = new IngredientsItem();
        item.setName(request.getName());
        item.setCategory(category);

        IngredientsItem saved = ingredientsItemRepository.save(item);
        category.getIngredients().add(saved);

        return saved;
    }

    @Override
    public List<IngredientsItem> findRestaurantIngredients(Long restaurantId) {

        List<IngredientsItem> ingredientsItems = ingredientsItemRepository.findByRestaurant_Id(restaurantId);
        return ingredientsItems;
    }

    @Override
    public IngredientsItem updateStock(Long id) {

        IngredientsItem item = findIngredientsItemById(id);
        item.setIsStoke(!item.getIsStoke());
        return ingredientsItemRepository.save(item);
    }

    @Override
    public IngredientsItem findIngredientsItemById(Long id) {

        IngredientsItem item = ingredientsItemRepository.findById(id).orElseThrow(() -> new NotFoundException("ingredients item not found"));
        return item;
    }

}
