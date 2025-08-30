package com.zosh.dto;


import com.zosh.entity.Category;
import com.zosh.entity.IngredientsItem;
import com.zosh.entity.Restaurant;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class FoodRequest {

    private String name;

    private String description;

    private Long price;

    private Long categoryId;

    private List<String> images;

    private Boolean available;

    private Boolean isVegetarian;

    private Boolean isSeasonal;

    private List<IngredientsItem> ingredients = new ArrayList<>();


}
