package com.zosh.service.impl;

import com.zosh.dto.OrderRequest;
import com.zosh.entity.*;
import com.zosh.exceptions.InvalidCredentialsException;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.AddressRepository;
import com.zosh.repository.OrderItemRepository;
import com.zosh.repository.OrderRepository;
import com.zosh.repository.RestaurantRepository;
import com.zosh.service.CartService;
import com.zosh.service.OrderService;
import com.zosh.service.RestaurantService;
import com.zosh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {


    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private CartService cartService;

    @Autowired
    private RestaurantRepository restaurantRepository;


    @Override
    public Order createOrder(OrderRequest request) {

        User user = userService.getLoggedInUser();

        Cart cart = cartService.findCartByUserId(user.getId());
        if (cart.getItem().isEmpty()) throw new InvalidCredentialsException("your cart is empty");

        Address shipAddress = request.getDeliveryAddress();
        Address savedAddress = addressRepository.save(shipAddress);

        if (!user.getAddresses().contains(savedAddress)){
            user.getAddresses().add(savedAddress);
        }

        Restaurant restaurant = restaurantService.findById(request.getRestaurantId());

        Order order = new Order();
        order.setCustomer(user);
        order.setRestaurant(restaurant);
        order.setDeliveryAddress(savedAddress);
        order.setStatus("PENDING");



        List<OrderItem> orderItemList = new ArrayList<>();
        for (CartItem item: cart.getItem()){

            OrderItem orderItem = new OrderItem();
            orderItem.setFood(item.getFood());
            orderItem.setPrice(item.getTotalPrice());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setIngredients(item.getIngredients());

            OrderItem savedOrderItem = orderItemRepository.save(orderItem);
            orderItemList.add(savedOrderItem);
        }

        order.setItems(orderItemList);
        order.setTotalItem(cart.getItem().size());
        order.setTotalPrice(cart.getTotal());

        Order savedOrder = orderRepository.save(order);
        restaurant.getOrders().add(savedOrder);

        return savedOrder;
    }


    @Override
    public Order updateOrder(Long orderId, String orderStatus) {

        Order order = findOrderById(orderId);

        if (orderStatus.equals("OUT_FOR_DELIVERY") ||
            orderStatus.equals("DELIVERED") ||
            orderStatus.equals("COMPLETED") ||
            orderStatus.equals("PENDING")
        ){

            order.setStatus(orderStatus);
            return orderRepository.save(order);
        }

        throw new InvalidCredentialsException("please a select a valid order status");
    }



    @Override
    public void cancelOrder(Long orderId) {

        User user = userService.getLoggedInUser();
        Restaurant restaurant = user.getRestaurant();
        Order order = findOrderById(orderId);
        order.getItems().clear();


        restaurant.getOrders().remove(order);
        restaurantRepository.save(restaurant);
    }

    @Override
    public List<Order> getUserOrders() {

        User user = userService.getLoggedInUser();
        return orderRepository.findByCustomer_Id(user.getId());
    }

    @Override
    public List<Order> getRestaurantOrders(Long restaurantId, String orderStatus) {

        List<Order> orders = orderRepository.findByRestaurant_Id(restaurantId);
        orders.forEach(order -> order.getRestaurant().setOrders(null));

        if (orderStatus != null){
            orders = orders.stream().filter(order -> order.getStatus().equals(orderStatus)).collect(Collectors.toList());

            return orders;
        }

        return orders;
    }

    @Override
    public Order findOrderById(Long orderId) {

        Order order = orderRepository.findById(orderId).orElseThrow(() -> new NotFoundException("order not found"));
//        order.getRestaurant().setOrders(null);
        return order;
    }

}
