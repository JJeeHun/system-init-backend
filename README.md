# system-init-backend

## 도메인

| Layer | 도메인 | 상태 |
|---|---|---|
| 0 | 계정(Account) | 완료 |
| 0 | 권한(Permission) | API 미구현 |
| 0 | 권한그룹(PermissionGroup) | API 미구현 |
| 0 | 메뉴(Menu) | 완료 |
| 0 | 공통코드(CommonCode) | 완료 |
| 0 | 시스템 설정(SystemSetting) | API 미구현 |
| 0 | 파일(StoredFile) | API 미구현 |
| 1 | 사용자-권한그룹(AccountPermissionGroup) | API 미구현 |
| 1 | 사용자-메뉴(AccountMenu) | API 미구현 |
| 1 | 권한그룹-메뉴(PermissionGroupMenu) | API 미구현 |
| 1 | 메뉴-권한(MenuPermission) | API 미구현 |
| 1 | 알림(Notification) | 완료 |

- 계정의 역할은 엔티티가 아니라 `Role` enum(`DEVELOPER`, `ADMIN`, `USER`)이고 `Account.role` 필드로 둔다.

## 모듈

| 모듈 | 패키지 | 내용 |
|---|---|---|
| `api` | `com.example.systeminitbackend` | 실행 진입점(bootJar), `config`, `presentation`, `query`, `infrastructure` |
| `system` | `com.example.systeminitbackend.system` | 시스템 도메인(`domain`), 도메인 조합(`application`) |

- `system`이 요구하는 구현체(`PasswordEncoder` 등)는 `api`의 `config`에서 `@Bean`으로 등록한다. `system` 모듈 테스트는 테스트 설정에서 구현체를 따로 넣는다.

- 의존 방향은 `api → system`이다. `system`은 `api`를 참조할 수 없다.
- 모든 모듈은 `com.example.systeminitbackend` 아래에 패키지를 둔다. 이 패키지 밖에 두면 컴포넌트·엔티티·Repository 스캔에서 빠진다.
- 모듈 공통 빌드 설정(Kotlin, JPA allOpen, Spring BOM)은 `buildSrc`의 `kotlin-spring-conventions` 플러그인에 있다. 새 모듈은 이 플러그인을 적용한다.

## 계층 구조

```
presentation(Controller)
  ├─ 생성·수정·삭제·단건 조회 → domain Service
  ├─ 목록·건수 등 화면 조회    → query QueryRepository
  └─ 조합 / 락                → application Facade → domain Service

domain: layer1 Service → layer0 Service (역방향 금지)
```

- system 모듈의 서비스와 Repository는 자기 생성·수정·삭제 처리에 필요한 것만 둔다. 처리에 필요한 조회(대상 조회 `getById`, 중복 검사 `exists...`, 다른 도메인의 존재 확인)는 system에 둔다.
- 목록·페이징·건수·검색처럼 화면이 필요로 하는 조회는 system에 두지 않는다. api 모듈 `query/{도메인}`의 `{엔티티}QueryRepository`에 둔다.
- 컨트롤러는 기본적으로 서비스를 직접 호출한다. 화면 조회는 QueryRepository를 직접 호출한다.
- 도메인이 원래 의존하는 관계(예: PermissionGroupMenu → PermissionGroup, Menu)는 서비스가 직접 의존한다.
- 파사드는 컨트롤러 기준으로 여러 서비스 조합이나 락 처리가 필요할 때만 application에 둔다.

## 삭제와 매핑 정리

- 계정·메뉴·권한·권한그룹을 삭제하면 그 엔티티를 참조하는 매핑도 같은 트랜잭션에서 소프트 삭제한다.
- 이 처리는 system 모듈 `application/{도메인}/{엔티티}Facade.delete()`가 맡는다. layer0 서비스는 layer1을 호출할 수 없기 때문이다.
- layer0 서비스의 `delete()`는 `internal`이다. api 모듈은 파사드의 `delete()`만 호출할 수 있다.

| 삭제 대상 | 함께 삭제하는 매핑 |
|---|---|
| 계정 | 사용자-권한그룹, 사용자-메뉴 |
| 메뉴 | 권한그룹-메뉴, 사용자-메뉴, 메뉴-권한 |
| 권한 | 메뉴-권한 |
| 권한그룹 | 사용자-권한그룹, 권한그룹-메뉴 |

## 연관관계

- 엔티티 간 JPA 연관관계(`@ManyToOne` 등)는 쓰지 않는다. 다른 엔티티는 id(`accountId`, `menuId` 등)로만 참조한다.
- 참조 대상 존재 여부는 서비스에서 조회로 검증한다.
- 연관관계는 모두 지연 로딩으로 둔다. `@ManyToOne`·`@OneToOne`은 기본값이 EAGER라서 `fetch = FetchType.LAZY`를 명시한다.
- 연관 엔티티 조회는 아래 순서로 올린다. 앞 단계에서 조회 문제(N+1, 성능 저하 등)가 확인될 때만 다음 단계로 간다.
  1. 지연 로딩으로 조회한다. 컬렉션은 batch fetch(`default_batch_fetch_size`)로 묶여 조회된다.
  2. Repository 메서드에 `@EntityGraph`를 둔다.
  3. JPQL `join fetch`를 쓴다. 이후 단계도 같은 기준으로 올린다.
- 연관관계나 aggregate root 구성이 필요해 보이면 바로 적용하지 않는다. 필요한 이유와 구성안을 사용자에게 제시하고, 확인받은 뒤 적용한다.
- 코드에 이미 있는 연관관계·aggregate는 승인을 받은 것이다. 이 규칙에 맞추려고 그 코드를 바꾸지 않는다.
- 이 승인은 이미 있는 코드에만 해당한다. 새 연관관계·aggregate는 기존 코드와 구조가 같아도 위 절차로 확인받는다.

## 권한 경로

- 권한은 경로 조각(`pathSegment`) 트리다. 예: root `users`, 자식 `test` → `/users/test`
- 전체 경로(`fullPath`)는 저장하지 않고 엔티티에서 부모를 따라 계산한다. 경로 조각을 바꾸면 하위 경로가 함께 바뀐다.
- 같은 부모 아래에서 경로 조각은 중복될 수 없다. root끼리는 서비스가 조회로 검사한다.
- 경로는 버전 prefix(`/api/v1`) 없이 저장한다. 권한 체크는 요청 URI에서 `^/api/v\d+`를 떼어 낸 경로로 비교한다.
- `fullPath`는 지연 로딩으로 계산하므로 DB 세션 안에서 읽는다.

## 권한 체크

- 권한은 메뉴 단위로 준다. 권한(API)은 메뉴에 연결하고(메뉴-권한), 사용자는 메뉴를 통해서만 권한을 받는다.
- 권한그룹은 메뉴와 메뉴별 CRUD(`canView`·`canCreate`·`canUpdate`·`canDelete`)의 묶음이다(권한그룹-메뉴). 사용자에게 권한그룹을 배정한다(사용자-권한그룹).
- 사용자-메뉴는 사용자별 예외다. 사용자-메뉴에 그 메뉴 행이 있으면 그 행의 CRUD만 쓰고 권한그룹은 보지 않는다. 행이 없으면 사용자에게 배정된 권한그룹들의 CRUD를 합집합(OR)으로 계산한다.
  - 메뉴 추가: CRUD를 켠 행을 넣는다. 예: 권한그룹 없이 메뉴 하나만 쓰는 게스트 계정
  - 메뉴 빼기: CRUD를 모두 `false`로 둔 행을 넣는다.
- 체크 순서
  1. 요청 URI(버전 prefix 제외)로 권한(API)을 찾는다.
  2. 그 권한이 연결된 메뉴들을 찾는다.
  3. 메뉴마다 위 규칙으로 사용자의 CRUD를 계산한다.
  4. HTTP 메서드를 CRUD에 대응시켜 판정한다. `GET`=조회, `POST`=생성, `PUT`·`PATCH`=수정, `DELETE`=삭제. 메뉴 중 하나라도 허용하면 통과한다.
- 권한으로 등록하지 않은 API(로그인, 내 정보, 공통 조회 등)는 로그인 여부만 확인한다.
- 여러 메뉴에서 같이 쓰는 API는 메뉴-권한을 메뉴마다 연결한다.

## 트랜잭션

- 서비스에 `@Transactional`을 둔다.
- 기본 전파(REQUIRED)로 상위 트랜잭션이 있으면 합류하므로 트랜잭션은 하나만 열린다.

## 엔티티 반환과 트랜잭션

- `open-in-view: false`로 둔다. 요청 전체 동안 DB 커넥션을 붙잡지 않는다.
- 서비스는 엔티티를 반환해도 된다. 컨트롤러는 엔티티를 응답으로 내보내지 않고 응답 DTO로 변환한다.
- 컨트롤러 메서드에는 기본적으로 `@Transactional`을 두지 않는다. DTO 변환에 지연 로딩이 필요한 조회 메서드에만 `@Transactional(readOnly = true)`를 둔다.
- 생성·수정·삭제의 응답 DTO는 지연 로딩 없이 만들 수 있는 필드로 구성한다. 지연 로딩이 꼭 필요하면 사용자에게 확인받는다.
- 외부 호출(메일·외부 API 등)은 서비스로 분리하고, 컨트롤러 트랜잭션 안에서 호출하지 않는다.
- api 모듈에 DTO를 반환하는 서비스를 두면 컨트롤러의 `@Transactional`을 그 서비스로 옮긴다.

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
- 삭제된 행까지 포함해 존재 여부만 확인할 때는 native 쿼리를 쓴다. 예: 계정 로그인 ID·이메일 중복 검사
- 삭제된 행의 데이터를 조회하거나 다뤄야 하면 같은 테이블을 매핑하고 `@SQLRestriction`이 없는 엔티티를 따로 선언한다.
- DB 유니크 제약은 계정(Account)만 유지한다.
- 그 외 도메인은 생성 시 서비스에서 `exists...`로 중복을 사전 체크한다. 삭제된 행은 체크 대상이 아니므로 삭제 후 같은 키로 재등록할 수 있다.
- 관리자·운영자용 시스템 관리 기능이라 동시 생성 경합은 고려하지 않는다.

## Repository

- `JpaRepository` 대신 `system/domain/common/BaseRepository`를 상속한다.
- `BaseRepository`는 `save`, `findById`(nullable 반환)만 제공한다. 필요 없는 메서드는 노출하지 않는다.
- 도메인별로 필요한 메서드(`exists...` 등)만 추가로 선언한다.
- 기본 메서드가 다 필요하지 않은 도메인은 `Repository<T, Long>`을 직접 상속한다.
- api 모듈의 QueryRepository도 `Repository<T, Long>`을 직접 상속하고, 화면 조회에 필요한 메서드(`findAll(Pageable): Slice`, `count` 등)만 선언한다.

## 엔드포인트

### 경로

- `/api/v{버전}/{자원}` 형식이다. 현재 버전은 `v1`이다.
- 버전은 전역 prefix가 아니라 컨트롤러 `@RequestMapping`에 직접 쓴다. 일부 API만 다음 버전으로 올려 공존시킬 수 있다.
- 자원 이름은 복수형, 소문자 kebab-case를 쓴다. 예: `/api/v1/accounts`, `/api/v1/common-code-groups`
- 연결 테이블(사용자-권한그룹, 권한그룹-메뉴 등)도 최상위 자원으로 둔다. 예: `/api/v1/permission-group-menus`

### 기본 동작

| 동작 | 메서드 | 경로 | 응답 |
|---|---|---|---|
| 생성 | `POST` | `/api/v1/{자원}` | 201 + 생성된 객체 |
| 단건 조회 | `GET` | `/api/v1/{자원}/{id}` | 200 |
| 목록 조회 | `GET` | `/api/v1/{자원}` | 200 + `SliceResult` |
| 건수 조회 | `GET` | `/api/v1/{자원}/count` | 200 + `CountResult` |
| 수정 | `PUT` | `/api/v1/{자원}/{id}` | 200 + 수정된 객체 |
| 삭제 | `DELETE` | `/api/v1/{자원}/{id}` | 204 (소프트 삭제) |

- 수정할 필드가 없는 자원은 `PUT`을 두지 않는다. 예: 사용자-권한그룹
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
| 400 | 메시지 키 (예: `system.menu.code.duplicate`) | 엔티티 검증·중복 체크 실패(`DomainException`) |
| 400 | `INVALID_INPUT` | 요청 값 검증 실패 |
| 400 | `INVALID_SORT` | 정렬할 수 없는 필드 |
| 400 | `INVALID_BODY` | 요청 본문 파싱 실패 |

- `message`는 요청 언어(`Accept-Language`)에 맞춰 메시지 파일에서 가져온다.

## 메시지

- 사용자에게 보이는 메시지(예외·검증·응답 문구)는 코드에 문장으로 하드코딩하지 않는다. 코드에는 메시지 키를 쓰고, 문장은 메시지 파일에 둔다.
- 로그 메시지는 한국어로 쓰고, 메시지 파일로 빼지 않는다.
- 메시지 파일은 모듈마다 둔다. `spring.messages.basename`에 등록되어 있다.
  - system: `system/src/main/resources/messages/system.properties`
  - api: `api/src/main/resources/messages/api.properties`
- 키 형식은 `{모듈}.{도메인}.{필드}.{규칙}`이다. 예: `system.menu.code.duplicate`
- 대상이 없을 때의 키는 `{모듈}.{도메인}.notFound`이다.
- 도메인 검증은 `requireDomain(조건, 키, 인자...)`로 한다. 인자는 메시지의 `{0}`, `{1}`에 순서대로 들어간다.
- 대상이 없으면 `throw NoSuchElementException(키)`로 던진다.
- 요청 DTO 검증 메시지는 `message = "{키}"`로 쓴다.
- 메시지 파일에서 키는 해당 도메인 섹션(`# ===== 도메인 =====`) 안에 이름순으로 넣는다. 섹션이 없으면 새로 만든다.
- 인자가 있는 메시지에서 작은따옴표는 `''`로 쓴다. 인자가 있으면 MessageFormat으로 처리되기 때문이다.
- 지금은 한국어 기본 파일만 있다. 다른 언어는 `system_en.properties`처럼 언어 접미사를 붙인 파일을 추가한다.
