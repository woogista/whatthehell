# 빠른 시작 가이드

## 1️⃣ 네이버 API 키 발급 (5분)

https://developers.naver.com/apps/#/register

1. 애플리케이션 등록
2. **검색 API** 선택
3. Client ID, Client Secret 복사

## 2️⃣ application.yml 수정

```yaml
naver:
  client-id: 복사한_CLIENT_ID
  client-secret: 복사한_CLIENT_SECRET
```

## 3️⃣ 서버 실행

```bash
./gradlew bootRun
```

## 4️⃣ 테스트

### 브라우저에서 테스트:
```
http://localhost:8080/api/restaurants/nearby?latitude=37.5665&longitude=126.9780&radius=1000
```

### 앱에서 호출:
```kotlin
// Retrofit
@POST("api/restaurants/nearby")
suspend fun getNearbyRestaurants(
    @Body request: RestaurantRequest
): List<RestaurantResponse>

// 사용
val restaurants = api.getNearbyRestaurants(
    RestaurantRequest(
        latitude = 37.5665,
        longitude = 126.9780,
        radius = 1000
    )
)
```

## 5️⃣ 앱 설정

### BaseURL 설정:
```kotlin
// 에뮬레이터
private const val BASE_URL = "http://10.0.2.2:8080/"

// 실제 디바이스
private const val BASE_URL = "http://YOUR_COMPUTER_IP:8080/"
```

끝! 🎉
