package com.zosh.controller;


import com.zosh.dto.AddCartItemRequest;
import com.zosh.dto.UpdateCartItemRequest;
import com.zosh.entity.Cart;
import com.zosh.entity.CartItem;

import com.zosh.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {


    @Autowired
    private CartService cartService;


    @PutMapping("/add")
    public ResponseEntity<CartItem> addItemToCart(@RequestBody AddCartItemRequest request){

        CartItem cartItem = cartService.addItemToCart(request);
        return ResponseEntity.ok(cartItem);
    }

    @PutMapping("/item/update")
    public ResponseEntity<CartItem> updateCartItemQuantity(@RequestBody UpdateCartItemRequest request){

        CartItem cartItem = cartService.updateCartItemQuantity(request);
        return ResponseEntity.ok(cartItem);
    }

    @GetMapping("/item/{cartItemId}")
    public ResponseEntity<CartItem> findCartItemById(@PathVariable Long cartItemId){

        CartItem cartItem = cartService.findCartItemById(cartItemId);
        return ResponseEntity.ok(cartItem);
    }


    @DeleteMapping("/item/remove/{cartItemId}")
    public ResponseEntity<Cart> removeItemFromCart(@PathVariable Long cartItemId){

        Cart cart = cartService.removeItemFromCart(cartItemId);
        return ResponseEntity.ok(cart);
    }


    @GetMapping("/total/{cartId}")
    public ResponseEntity<Long> calculateCartTotals(@PathVariable Long cartId){

        Long total = cartService.calculateCartTotals(cartId);
        return ResponseEntity.ok(total);
    }


    @GetMapping("/{cartId}")
    public ResponseEntity<Cart> findCartById(@PathVariable Long cartId){

        Cart cart = cartService.findCartById(cartId);
        return ResponseEntity.ok(cart);
    }

    @PutMapping("/clear")
    public ResponseEntity<Cart> clearCart(){

        Cart cart = cartService.clearCart();
        return ResponseEntity.ok(cart);
    }

}
