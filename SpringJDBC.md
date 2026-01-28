🚀 Spring Boot CRUD Project
Spring Boot와 JPA를 활용한 기본적인 게시판(또는 도메인명) API 서버입니다.
효율적인 데이터 처리와 계층형 아키텍처 설계를 목표로 제작되었습니다.

📌 Key Features
Create: 새로운 데이터를 검증 후 DB에 저장합니다.

Read: 전체 목록 조회 및 ID 기반 상세 조회를 지원합니다 (Paging 처리 포함).

Update: Dirty Checking(변경 감지)을 이용한 데이터 수정을 지원합니다.

Delete: 논리 삭제(Soft Delete) 또는 물리 삭제를 수행합니다.

Validation: Spring Boot Starter Validation을 통한 입력값 검증.

Exception Handling: @RestControllerAdvice를 이용한 공통 에러 응답 처리.
