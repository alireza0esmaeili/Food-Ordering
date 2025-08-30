package com.zosh.controller;


import com.zosh.dto.FoodRequest;
import com.zosh.dto.Response;
import com.zosh.entity.Food;
import com.zosh.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {

    @Autowired
    private FoodService foodService;


    @PostMapping("/create")
    public ResponseEntity<Food> create(@RequestBody FoodRequest request){

        Food food = foodService.create(request);
        return ResponseEntity.ok(food);
    }

    @DeleteMapping("/delete/{foodId}")
    public ResponseEntity<Response> delete(@PathVariable Long foodId){

        foodService.deleteFood(foodId);
        Response response = new Response();
        response.setMessage("food deleted successfully");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Food>> getRestaurantsFood(@RequestParam(required = false) Long restaurantId,
                                                         @RequestParam(required = false) Boolean isVeg,
                                                         @RequestParam(required = false) Boolean nonVeg,
                                                         @RequestParam(required = false) Boolean isSeasonal,
                                                         @RequestParam(required = false) String foodCategory

                                                         ){

        List<Food> food = foodService.getRestaurantsFood(restaurantId, isVeg, nonVeg, isSeasonal, foodCategory);
        return ResponseEntity.ok(food);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Food>> search(@RequestParam String keyword){

        List<Food> food = foodService.searchFood(keyword);
        return ResponseEntity.ok(food);
    }

    @GetMapping("/{foodId}")
    public ResponseEntity<Food> findFoodById(@PathVariable Long foodId){

        Food food = foodService.findFoodById(foodId);
        return ResponseEntity.ok(food);
    }

    @PutMapping("/updatestatus/{foodId}")
    public ResponseEntity<Food> updateAvailibilityStatus(@PathVariable Long foodId){

        Food food = foodService.updateAvailabilityStatus(foodId);
        return ResponseEntity.ok(food);
    }

}
