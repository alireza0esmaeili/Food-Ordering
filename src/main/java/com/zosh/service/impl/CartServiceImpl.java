package com.zosh.service.impl;

import com.zosh.dto.AddCartItemRequest;
import com.zosh.dto.UpdateCartItemRequest;
import com.zosh.entity.Cart;
import com.zosh.entity.CartItem;
import com.zosh.entity.Food;
import com.zosh.entity.User;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.CartItemRepository;
import com.zosh.repository.CartRepository;
import com.zosh.repository.FoodRepository;
import com.zosh.service.CartService;
import com.zosh.service.FoodService;
import com.zosh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {


    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private FoodService foodService;


    @Override
    public CartItem addItemToCart(AddCartItemRequest request) {

        User user = userService.getLoggedInUser();

        Food food = foodService.findFoodById(request.getFoodId());

        Cart cart = findCartByUserId(user.getId());

        for (CartItem cartItem: cart.getItem()){

            if (cartItem.getFood().equals(food)){

                Integer newQuantity = cartItem.getQuantity() + request.getQuantity();

                UpdateCartItemRequest updateCartItemRequest = new UpdateCartItemRequest();
                updateCartItemRequest.setCartItemId(cartItem.getId());
                updateCartItemRequest.setQuantity(newQuantity);

                return updateCartItemQuantity(updateCartItemRequest);
            }
        }

        CartItem cartItem = new CartItem();
        cartItem.setFood(food);
        cartItem.setCart(cart);
        cartItem.setQuantity(request.getQuantity());
        cartItem.setIngredients(request.getIngredients());
        cartItem.setTotalPrice(request.getQuantity() * food.getPrice());

        CartItem saved = cartItemRepository.save(cartItem);

        cart.getItem().add(saved);

        cart.setTotal(calculateCartTotals(cart.getId()));
        cartRepository.save(cart);

        return saved;
    }

    @Override
    public CartItem updateCartItemQuantity(UpdateCartItemRequest request) {

        CartItem cartItem = findCartItemById(request.getCartItemId());
        cartItem.setQuantity(request.getQuantity());
        cartItem.setTotalPrice(cartItem.getFood().getPrice() * request.getQuantity());

        CartItem saved = cartItemRepository.save(cartItem);
        return saved;
    }

    @Override
    public CartItem findCartItemById(Long cartItemId) {

        CartItem cartItem = cartItemRepository.findById(cartItemId).orElseThrow(() -> new NotFoundException("cart item not found"));
        return cartItem;
    }

    @Override
    public Cart removeItemFromCart(Long cartItemId) {

        User user = userService.getLoggedInUser();

        Cart cart = findCartByUserId(user.getId());

        CartItem cartItem = findCartItemById(cartItemId);

        cart.getItem().remove(cartItem);
        cart.setTotal(cart.getTotal() - cartItem.getFood().getPrice() * cartItem.getQuantity());

        return cartRepository.save(cart);
    }

    @Override
    public Long calculateCartTotals(Long cartId) {

        Cart cart = findCartById(cartId);

        Long total = 0L;

        for (CartItem cartItem: cart.getItem()){

            total += cartItem.getFood().getPrice() * cartItem.getQuantity();
        }

        return total;
    }

    @Override
    public Cart findCartById(Long cartId) {

        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new NotFoundException("cart not found"));
        return cart;
    }

    @Override
    public Cart findCartByUserId(Long userId) {

        Cart cart = cartRepository.findByCustomerId(userId);
        if (cart == null) throw new NotFoundException("cart not found with customer id : " + userId);
        return cart;
    }

    @Override
    public Cart clearCart() {

        User user = userService.getLoggedInUser();
        Cart cart = findCartByUserId(user.getId());
        cart.getItem().clear();
        cart.setTotal(0L);
        Cart saved = cartRepository.save(cart);
        return saved;
    }
}
