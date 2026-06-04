# Likelion Member Manager

서울여자대학교 멋쟁이사자처럼 14기 백엔드 10주차 개인 미니 프로젝트입니다.
멤버(아기사자/운영진)와 과제를 관리하는 REST API 서버이며, 전역 예외 처리와
정적 프론트엔드 연동을 포함합니다.

## 프로젝트 소개

- 멤버(LION/STAFF) 등록, 조회, 수정, 삭제 기능 제공
- 멤버별 과제 등록, 조회, 검색, 수정, 삭제 기능 제공
- `@RestControllerAdvice` 기반 전역 예외 처리로 일관된 JSON 에러 응답 반환
- `src/main/resources/static`에 배치된 프론트엔드와 연동하여 브라우저에서 동작 확인