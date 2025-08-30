package com.zosh.service;

import com.zosh.dto.OrderRequest;
import com.zosh.entity.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(OrderRequest request);

    Order updateOrder(Long orderId, String orderStatus);

    void cancelOrder(Long orderId);

    List<Order> getUserOrders();

    List<Order> getRestaurantOrders(Long restaurantId, String orderStatus);

    Order findOrderById(Long orderId);

}
