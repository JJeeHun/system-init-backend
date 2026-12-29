# system-init-backend

## 도메인

| Layer | 도메인 | 상태 |
|---|---|---|
| 0 | 계정(Account) | 완료 |
| 0 | 역할(Role) | 완료 |
| 0 | 메뉴(Menu) | 완료 |
| 0 | 공통코드(CommonCode) | 완료 |
| 0 | 파일(File) | 보류 |
| 1 | 계정-역할(AccountRole) | 완료 |
| 1 | 역할-메뉴(RoleMenu) | 완료 |
| 1 | 계정-메뉴(AccountMenu) | 변경 예정 |
| 1 | 감사로그(AuditLog) | 보류 |
| 1 | 알림(Notification) | 완료 |

## 모듈

| 모듈 | 패키지 | 내용 |
|---|---|---|
| `api` | `com.example.systeminitbackend` | 실행 진입점(bootJar), `config`, `presentation`, `infrastructure` |
| `system` | `com.example.systeminitbackend.system` | 시스템 도메인(`domain`) |

- `system`이 요구하는 구현체(`PasswordEncoder` 등)는 `api`의 `config`에서 `@Bean`으로 등록한다. `system` 모듈 테스트는 테스트 설정에서 구현체를 따로 넣는다.

- 의존 방향은 `api → system`이다. `system`은 `api`를 참조할 수 없다.
- 모든 모듈은 `com.example.systeminitbackend` 아래에 패키지를 둔다. 이 패키지 밖에 두면 컴포넌트·엔티티·Repository 스캔에서 빠진다.
- 모듈 공통 빌드 설정(Kotlin, JPA allOpen, Spring BOM)은 `buildSrc`의 `kotlin-spring-conventions` 플러그인에 있다. 새 모듈은 이 플러그인을 적용한다.

## 계층 구조

```
presentation(Controller)
  ├─ 기본         → domain Service
  └─ 조합 / 락    → application Facade → domain Service

domain: layer1 Service → layer0 Service (역방향 금지)
```

- 컨트롤러는 기본적으로 서비스를 직접 호출한다.
- 도메인이 원래 의존하는 관계(예: AccountMenu → Account, Menu)는 서비스가 직접 의존한다.
- 파사드는 컨트롤러 기준으로 여러 서비스 조합이나 락 처리가 필요할 때만 application에 둔다.

## 연관관계

- 엔티티 간 JPA 연관관계(`@ManyToOne` 등)는 기본적으로 쓰지 않는다.
- 다른 엔티티는 id(`accountId`, `menuId` 등)로만 참조한다.
- 참조 대상 존재 여부는 서비스에서 조회로 검증한다.

## 트랜잭션

- 서비스에 `@Transactional`을 둔다.
- 기본 전파(REQUIRED)로 상위 트랜잭션이 있으면 합류하므로 트랜잭션은 하나만 열린다.

## 엔티티 반환과 OSIV

- 서비스는 엔티티를 반환해도 된다.
- 컨트롤러는 엔티티를 응답으로 내보내지 않고 응답 DTO로 변환한다.
- `open-in-view: true`로 둔다. 컨트롤러에서 DTO 변환 시 지연 로딩과 batch fetch(IN 쿼리)가 동작한다.
- 트래픽이 커지면 false로 바꾸고 조회 쿼리를 정리한다.

## 락

- 기본은 JPA 낙관적 락(`@Version`)을 사용한다.
- 충돌 시 트랜잭션이 롤백되므로 재시도는 트랜잭션 밖(파사드)에서 한다.
- 여러 락을 묶어 잡고 푸는 처리는 파사드가 맡는다.
- 락을 잡는 파사드 메서드에는 `@Transactional`을 두지 않는다. 순서는 락 획득 → 트랜잭션 시작 → 커밋 → 락 해제.
- 여러 락은 항상 같은 순서(키 정렬)로 획득해 데드락을 막는다.
- 실제 처리(재고 차감·증가, 이력 등)는 서비스 트랜잭션 하나에서 한다.
- 경합이 심한 대상은 비관적 락(`SELECT ... FOR UPDATE`)을 검토한다.

## 소프트 삭제와 유니크

- 삭제는 `BaseEntity.delete()`로 `deleted = true`만 표시한다(소프트 삭제).
- 모든 엔티티에 `@SQLRestriction("deleted = false")`를 붙여 조회 시 삭제된 행을 자동 제외한다. 쿼리 메서드에 `DeletedFalse`를 붙이지 않는다.
- 삭제된 행을 다뤄야 하면 같은 테이블을 매핑하고 `@SQLRestriction`이 없는 엔티티를 따로 선언한다.
- DB 유니크 제약은 계정(Account)만 유지한다.
- 그 외 도메인은 생성 시 서비스에서 `exists...`로 중복을 사전 체크한다. 삭제된 행은 체크 대상이 아니므로 삭제 후 같은 키로 재등록할 수 있다.
- 관리자·운영자용 시스템 관리 기능이라 동시 생성 경합은 고려하지 않는다.

## Repository

- `JpaRepository` 대신 `system/domain/common/BaseRepository`를 상속한다.
- `BaseRepository`는 `save`, `findById`(nullable 반환), `findAll(Pageable): Slice`, `count`만 제공한다. 필요 없는 메서드는 노출하지 않는다.
- 도메인별로 필요한 메서드(`exists...` 등)만 추가로 선언한다.
- 기본 메서드가 다 필요하지 않은 도메인은 `Repository<T, Long>`을 직접 상속한다.

## 엔드포인트

### 경로

- `/api/v{버전}/{자원}` 형식이다. 현재 버전은 `v1`이다.
- 버전은 전역 prefix가 아니라 컨트롤러 `@RequestMapping`에 직접 쓴다. 일부 API만 다음 버전으로 올려 공존시킬 수 있다.
- 자원 이름은 복수형, 소문자 kebab-case를 쓴다. 예: `/api/v1/accounts`, `/api/v1/common-code-groups`
- 연결 테이블(계정-역할, 역할-메뉴 등)도 최상위 자원으로 둔다. 예: `/api/v1/role-menus`

### 기본 동작

| 동작 | 메서드 | 경로 | 응답 |
|---|---|---|---|
| 생성 | `POST` | `/api/v1/{자원}` | 201 + 생성된 객체 |
| 단건 조회 | `GET` | `/api/v1/{자원}/{id}` | 200 |
| 목록 조회 | `GET` | `/api/v1/{자원}` | 200 + `SliceResult` |
| 건수 조회 | `GET` | `/api/v1/{자원}/count` | 200 + `CountResult` |
| 수정 | `PUT` | `/api/v1/{자원}/{id}` | 200 + 수정된 객체 |
| 삭제 | `DELETE` | `/api/v1/{자원}/{id}` | 204 (소프트 삭제) |

- 수정할 필드가 없는 자원은 `PUT`을 두지 않는다. 예: 계정-역할
- 상태 하나만 바꾸는 동작은 `PATCH /api/v1/{자원}/{id}/{동작}`으로 둔다. 예: `PATCH /api/v1/notifications/{id}/read`

### 목록 조회

- 페이징 파라미터: `?page=0&size=20&sort=필드,desc`
- 기본값은 `size=20`, `id` 내림차순이다.
- 응답은 `Page`가 아니라 `Slice`다. 전체 건수가 필요하면 `/count`를 따로 호출한다.

  ```json
  { "content": [], "page": 0, "size": 20, "hasNext": false }
  ```

- 정렬 끝에 항상 `id`를 붙인다(`withIdTiebreaker`). 정렬 값이 같은 행이 페이지 사이에서 중복·누락되지 않게 한다.

### 요청·응답

- 요청 DTO는 `Create{자원}Request`, `Update{자원}Request`로 이름 짓고 `@Valid`로 검증한다.
- 응답 DTO는 `{자원}Response.from(entity)`로 변환한다. 엔티티를 그대로 내보내지 않는다.
- `code`처럼 생성 후 바꿀 수 없는 필드는 생성 요청에만 둔다.

### 에러 응답

```json
{ "code": "INVALID_INPUT", "message": "입력값이 올바르지 않습니다.", "fieldErrors": [{ "field": "name", "message": "..." }] }
```

| 상태 | code | 상황 |
|---|---|---|
| 404 | `NOT_FOUND` | 대상 없음(`NoSuchElementException`) |
| 400 | `INVALID_INPUT` | 요청 값 검증 실패 |
| 400 | `INVALID_SORT` | 정렬할 수 없는 필드 |
| 400 | `INVALID_BODY` | 요청 본문 파싱 실패 |

- 엔티티 검증·중복 체크에서 나는 `IllegalArgumentException`은 아직 핸들러가 없어 500으로 응답된다.
