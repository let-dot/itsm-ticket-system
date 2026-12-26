# Project: 기업용 유지보수 및 장애 처리(ITSM) 관리 시스템

## 1. 목적 및 작업자 맥락
- SI/SM 실무 환경에 맞춘 백엔드 API 시스템이다.
- 작업자는 Java/Spring 입문 단계이므로 가독성과 명확한 구조를 최우선으로 한다.

## 2. 기술 스택
- Java 21 / Spring Boot 4.x (4.2.1: Web, Data JPA, Security, Validation, Lombok)
- MySQL 8.0 / JWT 기반 RBAC (USER, ENGINEER, ADMIN)

## 3. 아키텍처 및 코딩 규칙
- Controller → Service → Repository 계층 분리를 엄수한다.
- Entity를 API 요청/응답에 직접 노출하지 않고 반드시 DTO로 변환한다.
- 모든 API는 공통 응답 객체(ApiResponse)로 반환하고, 예외는 @RestControllerAdvice로 처리한다.

## 4. SI/SM 도메인 규칙
- Soft Delete 적용: 물리 DELETE 대신 del_yn('N'/'Y') 컬럼을 업데이트하고, 기본 조회는 del_yn = 'N'으로 필터링한다.
- 핵심 테이블에 공통 감사 컬럼(created_at, updated_at, created_by, updated_by)을 포함한다.
- 티켓 상태/담당자 변경 시 단일 @Transactional 안에서 tickets 수정과 ticket_histories 저장을 동시에 수행한다.

## 5. 작업 및 설명 방식
- 핵심 Service 메서드와 복잡한 로직 위에 간결한 한글 주석을 작성한다.
- 한 번에 전체를 만들지 말고 요청한 단일 기능 단위로만 작업한다.
- 수정 후 ① 바꾼 파일과 이유, ② 핵심 실행 흐름을 입문자 눈높이로 요약한다.