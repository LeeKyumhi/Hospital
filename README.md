# Hospital

코드잇 부트캠프에서 병원 도메인을 JPA 엔티티로 설계하는 연습을 한 코드입니다.

## 학습 내용
- JPA 엔티티 매핑: `@Entity`, `@Table`, `@Id`, `@GeneratedValue(strategy = IDENTITY)`로 `prescriptions` 테이블을 매핑합니다.
- 다대일 연관관계: `@ManyToOne(fetch = LAZY)`와 `@JoinColumn`으로 처방이 진료기록과 약을 각각 참조합니다.
- 연결 엔티티: 진료기록과 약의 다대다 관계를 `Prescription`으로 풀고, 복용량(`dosage`)을 연결 엔티티의 속성으로 둡니다.
- 도메인 구성: 환자, 의사, 진료과, 예약, 결제, 알림 로그 등 병원 업무를 클래스와 Repository 단위로 나눕니다.
- 의존성: Spring Data JPA, Spring Web MVC, PostgreSQL 드라이버, Lombok을 사용합니다.

## 파일
| 파일 | 내용 |
|---|---|
| `src/main/java/com/sprint/mission/hospital/HospitalApplication.java` | 스프링 부트 시작 클래스 |
| `src/main/java/com/sprint/mission/hospital/Prescription.java` | 진료기록과 약을 연결하는 처방 엔티티 (복용량 포함) |
| `src/main/java/com/sprint/mission/hospital/MedicalRecord.java`, `Medicine.java` | 처방이 참조하는 진료기록, 약 |
| `src/main/java/com/sprint/mission/hospital/Patient.java`, `Doctor.java`, `Department.java` | 환자, 의사, 진료과 |
| `src/main/java/com/sprint/mission/hospital/Reservation.java`, `Payment.java`, `NotifyLog.java`, `Allergy.java` | 예약, 결제, 알림 로그, 알레르기 |
| `src/main/java/com/sprint/mission/hospital/*Repository.java` | 도메인별 Repository |
| `src/main/java/com/sprint/mission/hospital/PatientService.java`, `ReservationConfirmService.java` | 서비스 계층 |
| `src/test/java/com/sprint/mission/hospital/` | 테스트 클래스 |

## 실행
IntelliJ에서 `HospitalApplication`을 실행합니다. PostgreSQL이 필요하며, 접속 정보는 `src/main/resources/application.yaml`에 설정합니다.
