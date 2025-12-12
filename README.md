# Sample API

Spring Boot 기반의 샘플 REST API 프로젝트입니다.

[![GitHub](https://img.shields.io/badge/GitHub-Repository-blue)](https://github.com/Sanghun-Gwon/sample-api)

## 기술 스택

- Java 21
- Spring Boot 3.4.0
- Gradle 8.11.1 (Kotlin DSL)
- Springdoc OpenAPI (Swagger UI)
- Docker

## 프로젝트 구조

```
sample-api/
├── build.gradle.kts          # Gradle 빌드 설정
├── settings.gradle.kts       # Gradle 프로젝트 설정
├── gradlew                   # Gradle Wrapper (Unix)
├── Dockerfile                # Docker 이미지 빌드
├── docker-compose.yml        # Docker Compose 설정
├── .gitignore                # Git 제외 파일 설정
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/example/sampleapi/
    │   │       ├── SampleApiApplication.java    # 메인 애플리케이션
    │   │       └── controller/
    │   │           └── HelloController.java     # 샘플 컨트롤러
    │   └── resources/
    │       └── application.yml                  # 애플리케이션 설정
    └── test/
        └── java/
            └── com/example/sampleapi/
                └── SampleApiApplicationTests.java
```

## 실행 방법

### Docker (권장)

```bash
# 컨테이너 빌드 및 실행
docker compose up -d

# 로그 확인
docker compose logs -f

# 컨테이너 중지
docker compose down
```

### 로컬 실행

```bash
# 애플리케이션 실행
./gradlew bootRun

# 빌드
./gradlew build

# 테스트
./gradlew test
```

## API 문서 (Swagger)

애플리케이션 실행 후 아래 URL에서 API 문서를 확인할 수 있습니다:

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api-docs

## API 엔드포인트

| Method | URL | 설명 |
|--------|-----|------|
| GET | `/hello` | Hello 메시지 반환 |
| GET | `/hello?name={name}` | 이름을 포함한 Hello 메시지 반환 |
| GET | `/health` | 헬스 체크 |

## 사용 예시

```bash
# 기본 요청
curl http://localhost:8080/hello
# 응답: Hello, World!

# 이름 파라미터 포함
curl http://localhost:8080/hello?name=Spring
# 응답: Hello, Spring!

# 헬스 체크
curl http://localhost:8080/health
# 응답: OK
```
