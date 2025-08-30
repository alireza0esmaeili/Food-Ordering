package com.zosh.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.zosh.entity.Address;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderRequest {

    private Long restaurantId;

    private Address deliveryAddress;
}
