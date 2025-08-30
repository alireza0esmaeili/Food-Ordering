package com.zosh.controller;

import com.zosh.dto.OrderRequest;
import com.zosh.dto.Response;
import com.zosh.entity.Order;
import com.zosh.repository.OrderRepository;
import com.zosh.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {


    @Autowired
    private OrderService orderService;


    @PostMapping("/add")
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest request){

        Order order = orderService.createOrder(request);
        return ResponseEntity.ok(order);
    }

    @PutMapping("/update")
    public ResponseEntity<Order> updateOrder(@RequestParam Long orderId, @RequestParam(required = false) String orderStatus){

        Order order = orderService.updateOrder(orderId, orderStatus);
        return ResponseEntity.ok(order);
    }


    @DeleteMapping("/cancel")
    public ResponseEntity<Response> cancelOrder(@RequestParam Long orderId){

        orderService.cancelOrder(orderId);
        Response response = new Response();
        response.setStatus(200);
        response.setMessage("order cancelled successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/customer/orders")
    public ResponseEntity<List<Order>> customerOrders(){

        List<Order> orders = orderService.getUserOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/restaurant/orders")
    public ResponseEntity<List<Order>> getRestaurantOrders(@RequestParam Long orderId, @RequestParam(required = false) String orderStatus){

        List<Order> orders = orderService.getRestaurantOrders(orderId, orderStatus);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> findOrderById(@PathVariable Long orderId){

        Order order = orderService.findOrderById(orderId);
        return ResponseEntity.ok(order);
    }


}
