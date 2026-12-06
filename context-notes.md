# 작업 결정 기록

- 프로젝트는 Spring Boot 4.2.0, Java 25, Gradle을 사용한다.
- OpenTelemetry Spring Boot Starter로 자동 계측하고 HyperDX OTLP ingest를 대상으로 한다.
- HyperDX API 키와 서비스 식별자는 환경 변수로 관리한다.
- Spring Boot 4 내장 Starter의 trace OTLP endpoint 설정을 사용하고 HyperDX ingest URL은 `https://in-otel.hyperdx.io/v1/traces`로 지정한다.
- HyperDX 인증은 OTLP `authorization` 헤더에 `HYPERDX_API_KEY` 값을 전달한다.
- Spring Boot Starter는 trace OTLP 파이프라인만 자동 연결하며, application 로그는 Logback `OpenTelemetryAppender`와 `management.opentelemetry.logging.export.otlp` 설정이 추가로 필요하다.
- 로그 ingest URL 기본값은 `https://in-otel.hyperdx.io/v1/logs`이며 `OTEL_EXPORTER_OTLP_LOGS_ENDPOINT`로 덮을 수 있다.
- `opentelemetry-logback-appender-1.0:2.34.0-alpha`는 프로젝트의 OpenTelemetry SDK 1.68.0과 버전을 맞춘다.
