package com.zosh.service.impl;

import com.zosh.dto.FoodRequest;
import com.zosh.dto.IngredientsItemRequest;
import com.zosh.entity.Category;
import com.zosh.entity.Food;
import com.zosh.entity.IngredientsItem;
import com.zosh.entity.User;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.*;
import com.zosh.service.FoodService;
import com.zosh.service.IngredientsService;
import com.zosh.service.RestaurantService;
import com.zosh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private IngredientsItemRepository ingredientsItemRepository;



    @Override
    public Food create(FoodRequest request) {

        User user = userService.getLoggedInUser();

        Food food = new Food();

        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(() -> new NotFoundException("category not found"));

        food.setName(request.getName());
        food.setDescription(request.getDescription());
        food.setPrice(request.getPrice());
        food.setFoodCategory(category);
        food.setImages(request.getImages());
        food.setAvailable(request.getAvailable());
        food.setIsVegetarian(request.getIsVegetarian());
        food.setIsSeasonal(request.getIsSeasonal());


        List<IngredientsItem> ingredients = new ArrayList<>();
        for (IngredientsItem item: request.getIngredients()){

            IngredientsItem ingredient = ingredientsItemRepository.save(item);
            ingredients.add(ingredient);
        }
        food.setIngredients(ingredients);

        food.setRestaurant(user.getRestaurant());
        Food savedFood = foodRepository.save(food);

        user.getRestaurant().getFoods().add(savedFood);
        return savedFood;
    }

    @Override
    public void deleteFood(Long foodId) {

        User user = userService.getLoggedInUser();
        Food food = findFoodById(foodId);
        user.getRestaurant().getFoods().removeIf(f -> f.getId().equals(foodId));
        restaurantRepository.save(user.getRestaurant());
    }

    @Override
    public List<Food> getRestaurantsFood(Long restaurantId, Boolean isVeg, Boolean nonVeg, Boolean isSeasonal, String foodCategory) {


        List<Food> filtered = foodRepository.findAll().stream().filter(food -> {
            boolean matches = true;

            if (restaurantId != null){
                matches = matches && food.getRestaurant().getId().equals(restaurantId);
            }
            if (isVeg != null)
                matches = matches && food.getIsVegetarian().equals(isVeg);

            // نکته: شرط nonVeg معمولاً نیاز نیست چون همون عکس isVeg هست
            if (nonVeg != null)
                matches = matches && food.getIsVegetarian().equals(!nonVeg);

            if (isSeasonal != null)
                matches = matches && food.getIsSeasonal().equals(isSeasonal);

            if (foodCategory != null)
                matches = matches && food.getFoodCategory().getName().equalsIgnoreCase(foodCategory);

            return matches;

        }).collect(Collectors.toList());

        return filtered;
    }

    @Override
    public List<Food> searchFood(String keyword) {
        return foodRepository.searchFood(keyword);
    }

    @Override
    public Food findFoodById(Long foodId) {
        return foodRepository.findById(foodId).orElseThrow(() -> new NotFoundException("food not found"));
    }

    @Override
    public Food updateAvailabilityStatus(Long foodId) {

        Food food = findFoodById(foodId);
        food.setAvailable(!food.getAvailable());
        return foodRepository.save(food);
    }
}
