package com.example.whatthehell.controller

import com.example.whatthehell.dto.RestaurantRequest
import com.example.whatthehell.dto.RestaurantResponse
import com.example.whatthehell.service.RestaurantService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin(origins = ["*"])
class RestaurantController(
    private val restaurantService: RestaurantService
) {
    
    // POST 방식 - 앱에서 이걸 사용하세요!
    @PostMapping("/nearby")
    fun getNearbyRestaurants(
        @RequestBody request: RestaurantRequest
    ): List<RestaurantResponse> {
        return restaurantService.searchNearby(request)
    }
    
    // GET 방식 - 테스트용
    @GetMapping("/nearby")
    fun getNearbyRestaurantsGet(
        @RequestParam latitude: Double,
        @RequestParam longitude: Double,
        @RequestParam(defaultValue = "1000") radius: Int
    ): List<RestaurantResponse> {
        return restaurantService.searchNearby(
            RestaurantRequest(latitude, longitude, radius)
        )
    }
}
