# 중고차 계약 관리 시스템 (Car Contract Management System)

## 📋 프로젝트 개요

중고차 딜러샵에서 사용하는 CLI 기반 계약 관리 프로그램입니다. 사용자, 직원, 차량, 계약 정보를 관리할 수 있습니다.

## 🏗️ 시스템 아키텍처

```
📦 carToy
├── 📁 src/main/java/org/example/
│   ├── 📁 dao/                    # 데이터 접근 계층
│   │   ├── CarDao.java
│   │   ├── ContractDao.java
│   │   ├── EmployeeDao.java
│   │   ├── UserDao.java
│   │   └── 📁 interfaces/         # DAO 인터페이스
│   ├── 📁 dto/                    # 데이터 전송 객체
│   │   ├── CarDto.java
│   │   ├── ContractDto.java
│   │   ├── EmployeeDto.java
│   │   └── UserDto.java
│   ├── 📁 service/                # 비즈니스 로직 계층
│   │   ├── CarService.java
│   │   ├── ContractService.java
│   │   ├── EmployeeService.java
│   │   ├── UserService.java
│   │   └── 📁 interfaces/         # 서비스 인터페이스
│   ├── 📁 enums/                  # 열거형
│   │   └── StateE.java           # 차량 상태 (AVAILABLE, SOLD, MAINTENANCE)
│   ├── 📁 util/                   # 유틸리티
│   │   └── DBUtil.java           # 데이터베이스 연결 관리
│   └── Main.java                 # 메인 클래스 (CLI 인터페이스)
```

## 🎯 주요 기능

### 👥 사용자 관리
- ✅ 사용자 등록
- 🔍 사용자 조회 (전체, ID별, 이름별, 전화번호별)
- ✏️ 사용자 정보 수정
- ❌ 사용자 삭제

### 👨‍💼 직원 관리
- ✅ 직원 등록
- 🔍 직원 조회 (전체, ID별, 이름별, 전화번호별)
- ✏️ 직원 정보 수정
- ❌ 직원 삭제

### 🚗 차량 관리
- ✅ 차량 등록 (브랜드, 모델, 가격, 주행거리, 사고여부)
- 🔍 차량 조회 (전체, ID별, 브랜드별, 상태별)
- ✏️ 차량 정보 수정
- ❌ 차량 삭제
- 🔄 차량 상태 관리 (판매가능, 판매완료, 정비중)

### 📜 계약 관리
- ✅ 계약 체결 (사용자-차량-직원 연결)
- 🔍 계약 조회 (전체, ID별, 사용자별, 직원별, 날짜별)
- 🚫 계약 수정 불가 (법적 구속력)
- 🚫 계약 삭제 불가 (영구 보존)
- 🔄 자동 차량 상태 업데이트 (계약 시 SOLD로 변경)

## 🛠️ 기술 스택

- **Language**: Java 17+
- **Database**: MySQL
- **Architecture**: 3-Layer Architecture (DAO → Service → CLI)
- **Design Pattern**: Builder Pattern, DAO Pattern

## 📊 데이터베이스 스키마

### 테이블 구조

```sql
-- 사용자 테이블
CREATE TABLE usrt_t (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone_num VARCHAR(20) NOT NULL
);

-- 직원 테이블
CREATE TABLE employee_t (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone_num VARCHAR(20) NOT NULL
);

-- 차량 테이블
CREATE TABLE car_t (
    car_id INT PRIMARY KEY AUTO_INCREMENT,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    price DOUBLE NOT NULL,
    mileage DOUBLE NOT NULL,
    state VARCHAR(20) NOT NULL,
    accident VARCHAR(10) NOT NULL
);

-- 계약 테이블
CREATE TABLE contract_t (
    contract_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    employee_id INT NOT NULL,
    car_id INT NOT NULL,
    contract_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES usrt_t(user_id),
    FOREIGN KEY (employee_id) REFERENCES employee_t(employee_id),
    FOREIGN KEY (car_id) REFERENCES car_t(car_id)
);
```

## 🚀 설치 및 실행

### 1. 사전 요구사항
- Java 17 이상
- MySQL 8.0 이상
- Maven (선택사항)

### 2. 데이터베이스 설정
```properties
# application.properties
db.url=jdbc:mysql://localhost:3307/hr?useSSL=false&serverTimezone=UTC
db.username=root
db.password=root1234
```

### 3. 프로젝트 실행
```bash
# 컴파일
javac -cp . src/main/java/org/example/*.java

# 실행
java -cp . org.example.Main
```

## 🎮 사용법

### 메인 메뉴
```
╔══════════════════════════════════════════╗
║           🚗 중고차 계약 관리 시스템       ║
╠══════════════════════════════════════════╣
║  1. 👥 사용자 관리                        ║
║  2. 👨‍💼 직원 관리                          ║
║  3. 🚗 차량 관리                          ║
║  4. 📜 계약 관리                          ║
║  0. 🚪 프로그램 종료                      ║
╚══════════════════════════════════════════╝
```

### 예제 워크플로우
1. **직원 등록** → 딜러샵 직원 정보 입력
2. **차량 등록** → 판매할 중고차 정보 입력
3. **사용자 등록** → 구매 고객 정보 입력
4. **계약 체결** → 사용자-차량-직원을 연결하여 계약 생성
5. **자동 상태 업데이트** → 차량 상태가 '판매완료'로 자동 변경

## ⭐ 주요 특징

### 🔒 데이터 무결성
- 계약 체결 시 차량 상태 자동 검증
- 계약 수정/삭제 불가 정책
- 트랜잭션 기반 안전한 데이터 처리

### 🏗️ 확장 가능한 구조
- 3-Layer Architecture로 관심사 분리
- Interface 기반 느슨한 결합
- Builder Pattern으로 객체 생성 최적화

## 🐛 알려진 이슈

현재 알려진 주요 이슈는 없습니다.

## 📈 향후 개발 계획

- [ ] 웹 인터페이스 추가
- [ ] 데이터 백업/복원 기능
- [ ] 계약서 PDF 생성
- [ ] 매출 통계 및 리포트
- [ ] 차량 이미지 관리

## 👨‍💻 개발자

**백종현** - 초기 개발 및 유지보수

---

*최종 업데이트: 2025년 9월 17일*