package com.zosh.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

import java.util.List;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddCartItemRequest {

    private Long foodId;

    private Integer quantity;

    private List<String> ingredients;
}
