# ConsoleMVC

Java Console 애플리케이션에서 **MVC 패턴**의 역할 분리를 보여주는 스켈레톤 프로젝트입니다.

---

## 패키지 구조

```
ConsoleMVC/
├── pom.xml
└── src/main/java/consolemvc/
    ├── Main.java                            ← Composition Root (의존성 조립)
    │
    ├── model/                               ← 비즈니스 로직 & 상태
    │   ├── Model.java                       │  공통 인터페이스
    │   ├── TodoStatus.java                  │  상태 열거형
    │   └── TodoItem.java                    │  도메인 모델
    │
    ├── view/                                ← 표시 & 입력만 담당
    │   ├── View.java                        │  View 인터페이스
    │   └── ConsoleView.java                 │  콘솔 구현체
    │
    ├── controller/                          ← 흐름 제어 & 조율
    │   ├── Controller.java                  │  Controller 인터페이스
    │   └── TodoController.java              │  액션 메서드 모음
    │
    └── repository/                          ← 데이터 접근 추상화
        ├── Repository.java                  │  CRUD 인터페이스
        └── InMemoryTodoRepository.java      │  인메모리 구현체
```

---

## 레이어 역할

| 레이어 | 책임 | 알고 있는 것 | 모르는 것 |
|--------|------|-------------|-----------|
| **Model** | 도메인 데이터, 비즈니스 규칙 | 자기 자신 | View, Controller |
| **View** | 화면 출력, 사용자 입력 수집 | 표시할 데이터 | Model 구조, Controller |
| **Controller** | 입력 해석, Model 호출, View 갱신 | Model + View 인터페이스 | 구체 구현체 |
| **Repository** | 데이터 영속성 추상화 | Model | Controller, View |

---

## MVC 흐름

```
사용자 입력
    │
    ▼
Controller.run()
    │  ① 입력 파싱
    │
    ├─▶ Repository (Model 조회/저장)
    │       │
    │       └─▶ Model (비즈니스 로직 실행)
    │
    └─▶ View.show*(result)
            │
            ▼
        화면 출력
```

---

## 핵심 설계 원칙

### 1. 인터페이스 기반 의존성
`TodoController`는 `Repository<TodoItem>`, `View`만 의존한다.  
콘솔 → GUI, 인메모리 → DB 교체 시 `Main.java`의 조립 코드만 수정하면 된다.

### 2. Composition Root
`Main.java`가 **유일하게** 구체 클래스를 `new`한다. 나머지 레이어는 구체 타입을 모른다.

### 3. 모델의 자율성
`TodoItem.advance()`가 상태 전이 규칙을 직접 캡슐화한다. Controller가 도메인 규칙을 알 필요가 없다.

### 4. View의 순수성
`ConsoleView`는 `System.out` / `Scanner`만 사용한다. 조건문·비즈니스 판단 로직이 없다.

---

## 실행

```bash
# Java 17+ / Maven 필요
mvn compile exec:java -Dexec.mainClass=consolemvc.Main

# 또는 패키징 후 실행
mvn package
java -jar target/ConsoleMVC-1.0.0.jar
```

---

## 확장 가이드

| 목적 | 해야 할 일 |
|------|-----------|
| DB 저장소로 교체 | `Repository<TodoItem>` 구현체 추가 후 `Main.java`에서 교체 |
| GUI View 추가 | `View` 구현체 추가 후 `Main.java`에서 교체 |
| 새 도메인 모델 | `model/` → `repository/` → `controller/` 순서로 추가 |
| DI 컨테이너 도입 | Spring IoC 컨테이너로 `Main.java`의 수동 조립을 교체 |
