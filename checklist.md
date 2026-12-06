# OpenTelemetry + HyperDX 작업 체크리스트

- [x] Spring Boot OpenTelemetry Starter 의존성 추가
- [x] HyperDX OTLP trace endpoint 및 환경 변수 설정 추가
- [x] Logback OTLP 앱ender 및 로그 export endpoint 설정
- [x] @Primary OpenTelemetry로 trace·log provider 조립 및 Logback 앱ender install
- [x] compileJava 성공 (기존 이슈로 test suite는 UTFDataFormatException으로 실패)