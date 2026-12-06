# 작업 이력

## 2026-12-05 — Gradle 구성 갱신 및 HTTP 클라이언트 마이그레이션

- Gradle Wrapper를 9.8.1에서 9.9.3으로 갱신했다.
- Spring Boot Gradle 플러그인을 4.1.1에서 4.2.0으로 갱신했다.
- GraalVM Native Build Tools 플러그인을 1.1.14에서 1.1.20으로 갱신했다.
- Spring Boot BOM이 관리하는 Jackson, Log4j, Logback, Tomcat의 개별 버전 재정의를 제거했다.
- Spring Boot 4에서 deprecated for removal 경고가 나는 `RestTemplate` 사용을 Kakao, Naver, Google 식당 검색 코드에서 `RestClient`로 전환했다.
- Google 검색 테스트의 HTTP mock을 `RestClient.Builder`에 연결하도록 갱신했다.
- 테스트 및 빌드는 실행하지 않았다.
- 커밋: `5d05c3b` — `Upgrade Gradle stack and migrate to RestClient`
- `origin/main`에 푸시 완료.
