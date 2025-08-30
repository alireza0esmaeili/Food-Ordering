package com.zosh.mapper;

import com.zosh.dto.RestaurantDto;
import com.zosh.entity.Restaurant;

public class EntityToDto {


    public static RestaurantDto RestaurantToDto(Restaurant restaurant){

        RestaurantDto dto = new RestaurantDto();
        dto.setTitle(restaurant.getName());
        dto.setImages(restaurant.getImages());
        dto.setDescription(restaurant.getDescription());
        dto.setId(restaurant.getId());
        return dto;
    }
}
