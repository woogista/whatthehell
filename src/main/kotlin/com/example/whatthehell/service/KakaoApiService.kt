package com.example.whatthehell.service

import com.example.whatthehell.dto.KakaoSearchResponse
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient

@Service
class KakaoApiService(
    @Value("\${kakao.api.key}") private val apiKey: String
) {

    private val webClient = WebClient.builder()
        .baseUrl("https://dapi.kakao.com/v2/local")
        .build()

    fun searchByKeyword(
        query: String,
        x: Double,
        y: Double,
        radius: Int = 1000,
        page: Int = 1
    ): KakaoSearchResponse? {
        return try {
            webClient.get()
                .uri { uriBuilder ->
                    uriBuilder
                        .path("/search/keyword.json")
                        .queryParam("query", query)
                        .queryParam("x", x)
                        .queryParam("y", y)
                        .queryParam("radius", radius)
                        .queryParam("page", page)
                        .queryParam("size", 15)
                        .queryParam("sort", "distance")
                        .build()
                }
                .header("Authorization", "KakaoAK $apiKey")
                .retrieve()
                .bodyToMono(KakaoSearchResponse::class.java)
                .block()
        } catch (e: Exception) {
            println("카카오 API 호출 실패: ${e.message}")
            e.printStackTrace()
            null
        }
    }

    fun searchMultiplePages(
        x: Double,
        y: Double,
        radius: Int = 1000,
        maxResults: Int = 30
    ): List<com.example.whatthehell.dto.KakaoPlace> {
        val allPlaces = mutableListOf<com.example.whatthehell.dto.KakaoPlace>()
        val pageSize = 15
        val maxPages = minOf((maxResults + pageSize - 1) / pageSize, 3)

        for (page in 1..maxPages) {
            val response = searchByKeyword("음식점", x, y, radius, page)

            if (response != null && response.documents.isNotEmpty()) {
                allPlaces.addAll(response.documents)
                println("페이지 $page: ${response.documents.size}개 가져옴")

                if (response.meta.isEnd) {
                    break
                }
            } else {
                break
            }

            if (page < maxPages) {
                Thread.sleep(50)
            }
        }

        println("총 ${allPlaces.size}개 가져옴")
        return allPlaces.take(maxResults)
    }
}