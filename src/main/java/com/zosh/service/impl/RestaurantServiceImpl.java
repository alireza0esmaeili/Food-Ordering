package com.zosh.service.impl;

import com.zosh.dto.RestaurantDto;
import com.zosh.dto.RestaurantRequest;
import com.zosh.entity.Address;
import com.zosh.entity.Restaurant;
import com.zosh.entity.User;
import com.zosh.entity.UserRole;
import com.zosh.exceptions.InvalidCredentialsException;
import com.zosh.exceptions.NotFoundException;
import com.zosh.mapper.EntityToDto;
import com.zosh.repository.AddressRepository;
import com.zosh.repository.RestaurantRepository;
import com.zosh.repository.UserRepository;
import com.zosh.service.RestaurantService;
import com.zosh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;


    @Override
    public Restaurant create(RestaurantRequest request) {

        User user = userService.getLoggedInUser();
        Address address = addressRepository.save(request.getAddress());
        Restaurant restaurant = new Restaurant();

        restaurant.setName(request.getName());
        restaurant.setDescription(request.getDescription());
        restaurant.setCuisineType(request.getCuisineType());
        restaurant.setAddress(address);
        restaurant.setContactInformation(request.getContactInformation());
        restaurant.setOpeningHours(request.getOpeningHours());
        restaurant.setImages(request.getImages());

        Restaurant saved = restaurantRepository.save(restaurant);

        user.setRole(UserRole.RESTAURANT_ADMIN);
        user.setRestaurant(saved);
        userRepository.save(user);

        return saved;

    }

    @Override
    public Restaurant update(RestaurantRequest request) {

        User user = userService.getLoggedInUser();

        if (user.getRestaurant() != null){
            Restaurant restaurant = findById(user.getRestaurant().getId());

            if (request.getName() != null) restaurant.setName(request.getName());
            if (request.getDescription() != null) restaurant.setDescription(request.getDescription());
            if (request.getCuisineType() != null) restaurant.setCuisineType(request.getCuisineType());

            return restaurantRepository.save(restaurant);
        }

        throw new InvalidCredentialsException("you don't have restaurant");
    }

    @Override
    public void deleteRestaurant(Long restaurantId) {

        restaurantRepository.delete(findById(restaurantId));
    }

    @Override
    public List<Restaurant> getAllRestaurant() {
        return restaurantRepository.findAll();
    }

    @Override
    public List<Restaurant> searchRestaurant(String query) {
        return restaurantRepository.findBySearchQuery(query);
    }

    @Override
    public Restaurant findById(Long restaurantId) {

        return restaurantRepository.findById(restaurantId).orElseThrow(() -> new NotFoundException("restaurant not found"));
    }


    @Override
    public RestaurantDto addToFavorites(Long restaurantId) {

        Restaurant restaurant = findById(restaurantId);
        RestaurantDto dto = EntityToDto.RestaurantToDto(restaurant);

        User user = userService.getLoggedInUser();

        if (user.getFavorites().contains(dto)) user.getFavorites().remove(dto);
        else user.getFavorites().add(dto);

        userRepository.save(user);

        return dto;
    }

    @Override
    public Restaurant updateRestaurantStatus(Long restaurantId) {

        Restaurant restaurant = findById(restaurantId);
        restaurant.setOpen(!restaurant.getIsOpen());
        restaurant.setIsOpen(restaurant.getOpen());
        return restaurantRepository.save(restaurant);
    }

}
