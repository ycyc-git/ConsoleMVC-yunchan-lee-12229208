# ConsoleMVC — Claude Code 가이드

## 프로젝트 개요
Java 17 / Maven Console 앱으로 MVC 역할 분리를 시연하는 스켈레톤. 예제 도메인은 Todo 관리.

## 빌드 & 실행
```bash
mvn compile exec:java -Dexec.mainClass=consolemvc.Main
mvn package && java -jar target/ConsoleMVC-1.0.0.jar
```

## 레이어 규칙
- **model/**: 도메인 로직만. `View`, `Controller`, `Repository` 참조 금지.
- **view/**: 출력·입력만. 비즈니스 조건문 금지.
- **controller/**: `View` + `Repository` 인터페이스만 의존. 구체 클래스 직접 참조 금지.
- **repository/**: `model/`만 참조. View·Controller 참조 금지.
- **Main.java**: 유일한 Composition Root. 구체 클래스 `new`는 여기서만.

## 새 도메인 추가 순서
1. `model/` — `Model` 인터페이스 구현체 작성
2. `repository/` — `Repository<T>` 구현체 작성
3. `controller/` — `Controller` 인터페이스 구현체 작성
4. `Main.java` — 조립
