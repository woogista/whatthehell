package com.example.whatthehell.dto

import com.fasterxml.jackson.annotation.JsonProperty

// 카카오 로컬 API - 카테고리 검색 응답
data class KakaoSearchResponse(
    val meta: KakaoMeta,
    val documents: List<KakaoPlace>
)

data class KakaoMeta(
    @JsonProperty("total_count") val totalCount: Int,
    @JsonProperty("pageable_count") val pageableCount: Int,
    @JsonProperty("is_end") val isEnd: Boolean
)

data class KakaoPlace(
    val id: String,
    @JsonProperty("place_name") val placeName: String,
    @JsonProperty("category_name") val categoryName: String,
    @JsonProperty("category_group_code") val categoryGroupCode: String,
    @JsonProperty("category_group_name") val categoryGroupName: String,
    val phone: String,
    @JsonProperty("address_name") val addressName: String,
    @JsonProperty("road_address_name") val roadAddressName: String,
    val x: String, // 경도
    val y: String, // 위도
    @JsonProperty("place_url") val placeUrl: String,
    val distance: String // 중심 좌표까지의 거리(m)
)
