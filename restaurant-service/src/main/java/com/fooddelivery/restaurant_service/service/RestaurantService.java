package com.fooddelivery.restaurant_service.service;

import com.fooddelivery.restaurant_service.dto.RestaurantDTO;
import com.fooddelivery.restaurant_service.model.Restaurant;

import java.util.List;

public interface RestaurantService {

    RestaurantDTO addRestaurant(RestaurantDTO dto);

    RestaurantDTO updateRestaurant(Long id, RestaurantDTO dto);

    void deleteRestaurant(Long id);

    List<RestaurantDTO> getAllRestaurants();

    RestaurantDTO getRestaurantById(Long id);
}
