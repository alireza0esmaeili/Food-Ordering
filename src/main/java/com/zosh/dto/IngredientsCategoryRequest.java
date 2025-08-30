package com.zosh.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class IngredientsCategoryRequest {

    private String name;

    private Long restaurantId;
}
