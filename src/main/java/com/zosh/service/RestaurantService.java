package com.zosh.service;

import com.zosh.dto.RestaurantDto;
import com.zosh.dto.RestaurantRequest;
import com.zosh.entity.Restaurant;

import java.util.List;

public interface RestaurantService {


    Restaurant create(RestaurantRequest request);

    Restaurant update(RestaurantRequest request);

    void deleteRestaurant(Long restaurantId);

    List<Restaurant> getAllRestaurant();

    List<Restaurant> searchRestaurant(String query);

    Restaurant findById(Long restaurantId);


    RestaurantDto addToFavorites(Long restaurantId);

    Restaurant updateRestaurantStatus(Long restaurantId);

}
