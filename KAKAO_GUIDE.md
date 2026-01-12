# 🎯 카카오 로컬 API 음식점 검색 가이드

## ✅ 왜 카카오인가?

| 기능 | 네이버 | 카카오 |
|------|-------|--------|
| **좌표 기반 검색** | ❌ 안됨 | ✅ 완벽 지원 |
| **거리순 정렬** | ❌ 없음 | ✅ 자동 |
| **카테고리 필터** | ❌ 없음 | ✅ 음식점만 |
| **무료 할당량** | 25,000/일 | 300,000/일 |

---

## 🚀 1단계: 카카오 API 키 발급 (3분)

### 1. 카카오 개발자 센터 접속
👉 **https://developers.kakao.com/**

### 2. 로그인 후 앱 만들기
- **내 애플리케이션** 메뉴 클릭
- **애플리케이션 추가하기** 클릭
- 앱 이름: whatthehell (아무거나)
- 회사 이름: 개인 (선택사항)

### 3. REST API 키 복사
- 생성된 앱 클릭
- **앱 키** 탭에서
- **REST API 키** 복사 (예: 1234567890abcdef1234567890abcdef)

### 4. 플랫폼 등록 (선택사항)
- **플랫폼** 탭 클릭
- **Web 플랫폼 등록**: http://localhost:8080

---

## ⚙️ 2단계: 프로젝트 설정

### 1. application.yml 수정
`src/main/resources/application.yml`:

```yaml
kakao:
  api:
    key: 여기에_복사한_REST_API_키_붙여넣기
```

**예시:**
```yaml
kakao:
  api:
    key: 1234567890abcdef1234567890abcdef
```

---

## 🏃 3단계: 서버 실행

```bash
./gradlew bootRun
```

---

## 🧪 4단계: 테스트

### 브라우저 테스트:
```
http://localhost:8080/api/restaurants/nearby?latitude=37.5665&longitude=126.9780&radius=1000
```

### curl 테스트:
```bash
curl "http://localhost:8080/api/restaurants/nearby?latitude=37.5665&longitude=126.9780"
```

### Postman 테스트:
```
POST http://localhost:8080/api/restaurants/nearby
Content-Type: application/json

{
  "latitude": 37.5665,
  "longitude": 126.9780,
  "radius": 1000
}
```

---

## 📱 5단계: 안드로이드 앱 연동

### 데이터 클래스:
```kotlin
data class RestaurantRequest(
    val latitude: Double,
    val longitude: Double,
    val radius: Int = 1000
)

data class RestaurantResponse(
    val name: String,
    val category: String,
    val address: String,
    val telephone: String,
    val latitude: Double,
    val longitude: Double
)
```

### API 호출:
```kotlin
// 현재 위치 가져오기
val location = fusedLocationClient.lastLocation.await()

// API 호출
val restaurants = api.getNearbyRestaurants(
    RestaurantRequest(
        latitude = location.latitude,
        longitude = location.longitude,
        radius = 1000
    )
)

// 결과: 거리순으로 정렬된 음식점 리스트!
```

---

## 🎯 주요 특징

### ✅ 좌표 기반 검색
```kotlin
// 정확한 위치로 검색!
latitude: 37.5665
longitude: 126.9780
radius: 1000  // 1km 반경
```

### ✅ 자동 거리순 정렬
```
1. 가장 가까운 음식점
2. 두 번째로 가까운 음식점
3. 세 번째로 ...
```

### ✅ 음식점만 필터링
- 카테고리 코드: **FD6** (음식점)
- 카페, 술집 등 다른 업종 제외

### ✅ 최대 45개까지 가져오기
- 페이지당 15개 × 3페이지 = 45개
- 코드에서는 30개로 제한

---

## 📊 응답 예시

```json
[
  {
    "name": "맛있는집",
    "category": "음식점 > 한식 > 한정식",
    "address": "서울 중구 세종대로 110",
    "telephone": "02-123-4567",
    "latitude": 37.5665,
    "longitude": 126.978
  },
  {
    "name": "좋은식당",
    "category": "음식점 > 일식 > 초밥,롤",
    "address": "서울 중구 태평로1가 31",
    "telephone": "02-987-6543",
    "latitude": 37.5666,
    "longitude": 126.9781
  }
]
```

---

## 🌍 다양한 위치 테스트

```
강남역: latitude=37.498, longitude=127.028
홍대:   latitude=37.556, longitude=126.925
잠실:   latitude=37.513, longitude=127.100
부산:   latitude=35.179, longitude=129.075
```

---

## ⚠️ 주의사항

### 1. API 키 보안
```yaml
# ❌ Git에 올리지 마세요
application.yml

# ✅ .gitignore에 추가
*.yml
```

### 2. 무료 할당량
- **일 300,000건** (충분함!)
- 초과 시 유료 전환

### 3. 반경 제한
- 최소: 0m
- 최대: 20,000m (20km)

---

## 🔧 문제 해결

### 1. 401 Unauthorized
```
→ REST API 키 확인
→ application.yml 저장 확인
```

### 2. 검색 결과 없음
```
→ radius 값을 늘려보기 (5000)
→ 좌표가 바다나 산이 아닌지 확인
```

### 3. 서버 실행 안됨
```bash
./gradlew clean build
./gradlew bootRun
```

---

## 🎉 완료!

이제 **정확한 좌표 기반**으로 주변 음식점을 가져올 수 있어요!

- ✅ 좌표만 보내면 됨
- ✅ 거리순 자동 정렬
- ✅ 최대 30개까지
- ✅ 음식점만 필터링

더 이상 지역명 추측 필요 없음! 🚀
