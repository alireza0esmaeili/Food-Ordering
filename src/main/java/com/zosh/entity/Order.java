package com.zosh.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;


    @ManyToOne
    private User customer;


    @JsonIgnore
    @ManyToOne
    private Restaurant restaurant;


    private Long totalAmount;


    @CreationTimestamp
    private Date createdAt;


    @ManyToOne
    private Address deliveryAddress;


    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();


    private Integer totalItem;


    private Long totalPrice;

    private String status;

}
