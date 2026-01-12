package com.example.whatthehell.service

import com.example.whatthehell.dto.RestaurantRequest
import com.example.whatthehell.dto.RestaurantResponse
import org.springframework.stereotype.Service

@Service
class RestaurantService(
    private val kakaoApiService: KakaoApiService
) {
    
    fun searchNearby(request: RestaurantRequest): List<RestaurantResponse> {
        println("검색 위치: (${request.latitude}, ${request.longitude}), 반경: ${request.radius}m")
        
        // 카카오 API는 경도(x), 위도(y) 순서
        val places = kakaoApiService.searchMultiplePages(
            x = request.longitude,
            y = request.latitude,
            radius = request.radius,
            maxResults = 30
        )
        
        println("총 ${places.size}개 음식점 발견")
        
        // 카카오 응답을 앱용 형태로 변환
        return places.map { place ->
            RestaurantResponse(
                name = place.placeName,
                category = place.categoryName,
                address = place.addressName,
                telephone = place.phone.ifEmpty { "정보 없음" },
                latitude = place.y.toDouble(),
                longitude = place.x.toDouble()
            )
        }
    }
}
