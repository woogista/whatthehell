package com.example.whatthehell.dto

// 앱에서 보낼 요청
data class RestaurantRequest(
    val latitude: Double,
    val longitude: Double,
    val radius: Int = 1000
)

// 앱으로 보낼 응답
data class RestaurantResponse(
    val name: String,
    val category: String,
    val address: String,
    val telephone: String,
    val latitude: Double,
    val longitude: Double
)
