package com.zosh.service;

import com.zosh.dto.AddCartItemRequest;
import com.zosh.dto.UpdateCartItemRequest;
import com.zosh.entity.Cart;
import com.zosh.entity.CartItem;

public interface CartService {

    CartItem addItemToCart(AddCartItemRequest request);

    CartItem updateCartItemQuantity(UpdateCartItemRequest request);

    CartItem findCartItemById(Long cartItemId);

    Cart removeItemFromCart(Long cartItemId);

    Long calculateCartTotals(Long cartId);

    Cart findCartById(Long cartId);

    Cart findCartByUserId(Long userId);

    Cart clearCart();

}
