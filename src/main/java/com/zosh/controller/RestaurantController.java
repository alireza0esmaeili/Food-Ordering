package com.zosh.controller;


import com.zosh.dto.Response;
import com.zosh.dto.RestaurantDto;
import com.zosh.dto.RestaurantRequest;
import com.zosh.entity.Restaurant;
import com.zosh.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {


    @Autowired
    private RestaurantService restaurantService;


    @PostMapping("/create")
    public ResponseEntity<Restaurant> create(@RequestBody RestaurantRequest request){

        return ResponseEntity.ok(restaurantService.create(request));
    }

    @PutMapping("/update")
    public ResponseEntity<Restaurant> update(@RequestBody RestaurantRequest request){

        return ResponseEntity.ok(restaurantService.update(request));
    }

    @DeleteMapping("/delete/{restaurantId}")
    public ResponseEntity<Response> deleteRestaurant(@PathVariable Long restaurantId){

        restaurantService.deleteRestaurant(restaurantId);
        Response response = new Response();
        response.setMessage("restaurant deleted successfully");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Restaurant>> getAllRestaurant(){

        return ResponseEntity.ok(restaurantService.getAllRestaurant());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Restaurant>> search(@RequestParam String searchValue){

        return ResponseEntity.ok(restaurantService.searchRestaurant(searchValue));
    }



    @PutMapping("/add-to-favorites/{restaurantId}")
    public ResponseEntity<RestaurantDto> addToFavorites(@PathVariable Long restaurantId){

        return ResponseEntity.ok(restaurantService.addToFavorites(restaurantId));
    }

    @PutMapping("/update-status/{restaurantId}")
    public ResponseEntity<Restaurant> updateStatus(@PathVariable Long restaurantId){

        return ResponseEntity.ok(restaurantService.updateRestaurantStatus(restaurantId));
    }

}
