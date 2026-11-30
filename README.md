# system-init-backend

## 도메인

| Layer | 도메인 | 상태 |
|---|---|---|
| 0 | 계정(Account) | 완료 |
| 0 | 역할(Role) | 엔티티만 |
| 0 | 메뉴(Menu) | 완료 |
| 0 | 공통코드(CommonCode) | 완료 |
| 0 | 파일(File) | 보류 |
| 1 | 계정-역할(AccountRole) | 엔티티만 |
| 1 | 역할-메뉴(RoleMenu) | 엔티티만 |
| 1 | 계정-메뉴(AccountMenu) | 변경 예정 |
| 1 | 감사로그(AuditLog) | 보류 |
| 1 | 알림(Notification) | 완료 |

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

- 유니크 제약은 유지한다.
- 삭제 후 같은 키로 재등록하는 경우의 처리(하드 삭제 또는 복원)는 서비스 개발 시 정한다.
