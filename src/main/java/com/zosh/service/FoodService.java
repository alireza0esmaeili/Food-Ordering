package com.zosh.service;

import com.zosh.dto.FoodRequest;
import com.zosh.entity.Food;

import java.util.List;

public interface FoodService {

    Food create(FoodRequest request);

    void deleteFood(Long foodId);

    List<Food> getRestaurantsFood(Long restaurantId, Boolean isVeg, Boolean nonVeg, Boolean isSeasonal, String foodCategory);

    List<Food> searchFood(String keyword);

    Food findFoodById(Long foodId);

    Food updateAvailabilityStatus(Long foodId);


}
