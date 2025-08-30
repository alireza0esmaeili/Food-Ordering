package com.zosh.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class IngredientsItemRequest {

    private String name;

    private Long restaurantId;

    private Long categoryId;

}
