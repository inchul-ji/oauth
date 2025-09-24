# Spring Security: JSON Login + OAuth2 (Google/Naver) + **Custom JWT Filter** (No Resource Server)

## What changed vs previous build?
- **Removed** `oauth2ResourceServer().jwt()`
- **Added** custom `JwtAuthFilter` (parses `Authorization: Bearer ...`, validates with JJWT, builds `AppPrincipal`)
- 401 responses via `RestAuthEntryPoint`
- Login (`/api/auth/login`) and Refresh (`/api/auth/refresh`) still handled by `AuthenticationFilter` (no controller)
- OAuth2 Login (Google/Naver) unchanged

## Quick start
```bash
mvn spring-boot:run
```

### 1) Login (ID/PW)
```bash
curl -s -X POST http://localhost:8080/api/auth/login   -H "Content-Type: application/json"   -d '{"username":"user@example.com","password":"password"}' | jq .
```

### 2) Call protected API (Custom Filter verifies JWT)
```bash
ACCESS=...
curl -s http://localhost:8080/api/me -H "Authorization: Bearer $ACCESS" | jq .
```

### 3) Refresh
```bash
curl -s -X POST http://localhost:8080/api/auth/refresh   -H "Content-Type: application/json"   -d '{"refreshToken":"REPLACE_WITH_REFRESH"}' | jq .
```

### Notes
- Token validation uses JJWT directly in `JwtAuthFilter`.
- On invalid/missing token accessing protected endpoints, `RestAuthEntryPoint` returns `401` JSON.
- To accept tokens from cookies, extend `JwtAuthFilter` to read from a cookie before header.

---

## Gradle로 실행하기

로컬에 Gradle이 설치되어 있다면:
```bash
gradle bootRun
```

Gradle Wrapper를 쓰고 싶다면(권장):
```bash
# 프로젝트 루트에서 한 번만 실행 (로컬에 gradle이 설치되어 있어야 함)
gradle wrapper --gradle-version 8.10.1
./gradlew bootRun
```

> 이 저장본에는 wrapper JAR를 포함하지 않았습니다. 위 명령으로 wrapper를 생성하세요.
