package org.example;

import org.example.dto.CarDto;
import org.example.dto.ContractDto;
import org.example.dto.EmployeeDto;
import org.example.dto.UserDto;
import org.example.enums.StateE;
import org.example.service.CarService;
import org.example.service.ContractService;
import org.example.service.EmployeeService;
import org.example.service.UserService;

import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final UserService userService = new UserService();
    private static final EmployeeService employeeService = new EmployeeService();
    private static final CarService carService = new CarService();
    private static final ContractService contractService = new ContractService();

    public static void main(String[] args) {
        System.out.println("=== 중고차 계약 관리 시스템에 오신 것을 환영합니다! ===\n");

        while (true) {
            try {
                showMainMenu();
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> userManagement();
                    case 2 -> employeeManagement();
                    case 3 -> carManagement();
                    case 4 -> contractManagement();
                    case 0 -> {
                        System.out.println("시스템을 종료합니다. 감사합니다!");
                        return;
                    }
                    default -> System.out.println("잘못된 선택입니다. 다시 선택해주세요.\n");
                }
            } catch (Exception e) {
                System.out.println("오류가 발생했습니다: " + e.getMessage() + "\n");
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("====================================");
        System.out.println("       중고차 계약 관리 시스템        ");
        System.out.println("====================================");
        System.out.println("1. 사용자 관리");
        System.out.println("2. 직원 관리");
        System.out.println("3. 차량 관리");
        System.out.println("4. 계약 관리");
        System.out.println("0. 프로그램 종료");
        System.out.println("====================================");
        System.out.print("메뉴를 선택하세요: ");
    }

    // 사용자 관리 메뉴
    private static void userManagement() {
        while (true) {
            System.out.println("\n=== 사용자 관리 ===");
            System.out.println("1. 전체 사용자 조회");
            System.out.println("2. ID로 사용자 조회");
            System.out.println("3. 이름으로 사용자 조회");
            System.out.println("4. 전화번호로 사용자 조회");
            System.out.println("5. 새 사용자 등록");
            System.out.println("6. 사용자 정보 수정");
            System.out.println("7. 사용자 삭제");
            System.out.println("0. 메인 메뉴로 돌아가기");
            System.out.print("선택: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> userService.findAll();
                case 2 -> {
                    System.out.print("조회할 사용자 ID: ");
                    int id = getIntInput();
                    userService.findById(id);
                }
                case 3 -> {
                    System.out.print("조회할 사용자 이름: ");
                    String name = scanner.nextLine();
                    userService.findByName(name);
                }
                case 4 -> {
                    System.out.print("조회할 전화번호: ");
                    String phoneNum = scanner.nextLine();
                    userService.findByPhoneNum(phoneNum);
                }
                case 5 -> createUser();
                case 6 -> updateUser();
                case 7 -> deleteUser();
                case 0 -> { return; }
                default -> System.out.println("잘못된 선택입니다.");
            }
        }
    }

    // 직원 관리 메뉴
    private static void employeeManagement() {
        while (true) {
            System.out.println("\n=== 직원 관리 ===");
            System.out.println("1. 전체 직원 조회");
            System.out.println("2. ID로 직원 조회");
            System.out.println("3. 이름으로 직원 조회");
            System.out.println("4. 전화번호로 직원 조회");
            System.out.println("5. 새 직원 등록");
            System.out.println("6. 직원 정보 수정");
            System.out.println("7. 직원 삭제");
            System.out.println("0. 메인 메뉴로 돌아가기");
            System.out.print("선택: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> employeeService.findAll();
                case 2 -> {
                    System.out.print("조회할 직원 ID: ");
                    int id = getIntInput();
                    employeeService.findById(id);
                }
                case 3 -> {
                    System.out.print("조회할 직원 이름: ");
                    String name = scanner.nextLine();
                    employeeService.findByName(name);
                }
                case 4 -> {
                    System.out.print("조회할 전화번호: ");
                    String phoneNum = scanner.nextLine();
                    employeeService.findByPhoneNum(phoneNum);
                }
                case 5 -> createEmployee();
                case 6 -> updateEmployee();
                case 7 -> deleteEmployee();
                case 0 -> { return; }
                default -> System.out.println("잘못된 선택입니다.");
            }
        }
    }

    // 차량 관리 메뉴
    private static void carManagement() {
        while (true) {
            System.out.println("\n=== 차량 관리 ===");
            System.out.println("1. 전체 차량 조회");
            System.out.println("2. ID로 차량 조회");
            System.out.println("3. 브랜드별 차량 조회");
            System.out.println("4. 상태별 차량 조회");
            System.out.println("5. 새 차량 등록");
            System.out.println("6. 차량 정보 수정");
            System.out.println("7. 차량 삭제");
            System.out.println("0. 메인 메뉴로 돌아가기");
            System.out.print("선택: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> carService.findAll();
                case 2 -> {
                    System.out.print("조회할 차량 ID: ");
                    int id = getIntInput();
                    carService.findById(id);
                }
                case 3 -> {
                    System.out.print("조회할 브랜드: ");
                    String brand = scanner.nextLine();
                    carService.findByBrand(brand);
                }
                case 4 -> findCarByState();
                case 5 -> createCar();
                case 6 -> updateCar();
                case 7 -> deleteCar();
                case 0 -> { return; }
                default -> System.out.println("잘못된 선택입니다.");
            }
        }
    }

    // 계약 관리 메뉴
    private static void contractManagement() {
        while (true) {
            System.out.println("\n=== 계약 관리 ===");
            System.out.println("1. 전체 계약 조회");
            System.out.println("2. ID로 계약 조회");
            System.out.println("3. 사용자별 계약 조회");
            System.out.println("4. 직원별 계약 조회");
            System.out.println("5. 차량별 계약 조회");
            System.out.println("6. 년도별 계약 조회");
            System.out.println("7. 년월별 계약 조회");
            System.out.println("8. 일자별 계약 조회");
            System.out.println("9. 새 계약 등록");
            System.out.println("0. 메인 메뉴로 돌아가기");
            System.out.print("선택: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> contractService.findAll();
                case 2 -> {
                    System.out.print("조회할 계약 ID: ");
                    int id = getIntInput();
                    contractService.findById(id);
                }
                case 3 -> findContractByUser();
                case 4 -> findContractByEmployee();
                case 5 -> findContractByCar();
                case 6 -> {
                    System.out.print("조회할 년도 (예: 2024): ");
                    String year = scanner.nextLine();
                    contractService.findByYear(year);
                }
                case 7 -> {
                    System.out.print("조회할 년월 (예: 2024-03): ");
                    String yearMonth = scanner.nextLine();
                    contractService.findByYearMonth(yearMonth);
                }
                case 8 -> {
                    System.out.print("조회할 날짜 (예: 2024-03-15): ");
                    String yearMonthDay = scanner.nextLine();
                    contractService.findByYearMonthDay(yearMonthDay);
                }
                case 9 -> createContract();
                case 0 -> { return; }
                default -> System.out.println("잘못된 선택입니다.");
            }
        }
    }

    // 사용자 생성
    private static void createUser() {
        System.out.println("\n=== 새 사용자 등록 ===");
        System.out.print("이름: ");
        String name = scanner.nextLine();
        System.out.print("전화번호: ");
        String phoneNum = scanner.nextLine();

        UserDto user = UserDto.builder()
                .name(name)
                .phoneNum(phoneNum)
                .build();

        userService.save(user);
    }

    // 사용자 수정
    private static void updateUser() {
        System.out.print("수정할 사용자 ID: ");
        int id = getIntInput();
        System.out.print("새 이름: ");
        String name = scanner.nextLine();
        System.out.print("새 전화번호: ");
        String phoneNum = scanner.nextLine();

        UserDto user = UserDto.builder()
                .id(id)
                .name(name)
                .phoneNum(phoneNum)
                .build();

        userService.update(user);
    }

    // 사용자 삭제
    private static void deleteUser() {
        System.out.print("삭제할 사용자 ID: ");
        int id = getIntInput();

        UserDto user = UserDto.builder().id(id).build();
        userService.delete(user);
    }

    // 직원 생성
    private static void createEmployee() {
        System.out.println("\n=== 새 직원 등록 ===");
        System.out.print("이름: ");
        String name = scanner.nextLine();
        System.out.print("전화번호: ");
        String phoneNum = scanner.nextLine();

        EmployeeDto employee = EmployeeDto.builder()
                .name(name)
                .phoneNum(phoneNum)
                .build();

        employeeService.save(employee);
    }

    // 직원 수정
    private static void updateEmployee() {
        System.out.print("수정할 직원 ID: ");
        int id = getIntInput();
        System.out.print("새 이름: ");
        String name = scanner.nextLine();
        System.out.print("새 전화번호: ");
        String phoneNum = scanner.nextLine();

        EmployeeDto employee = EmployeeDto.builder()
                .id(id)
                .name(name)
                .phoneNum(phoneNum)
                .build();

        employeeService.update(employee);
    }

    // 직원 삭제
    private static void deleteEmployee() {
        System.out.print("삭제할 직원 ID: ");
        int id = getIntInput();

        EmployeeDto employee = EmployeeDto.builder().id(id).build();
        employeeService.delete(employee);
    }

    // 차량 생성
    private static void createCar() {
        System.out.println("\n=== 새 차량 등록 ===");
        System.out.print("브랜드: ");
        String brand = scanner.nextLine();
        System.out.print("모델: ");
        String model = scanner.nextLine();
        System.out.print("가격: ");
        double price = getDoubleInput();
        System.out.print("주행거리: ");
        double mileage = getDoubleInput();
        System.out.print("사고 여부 (예: no, minor, major): ");
        String accident = scanner.nextLine();

        CarDto car = CarDto.builder()
                .brand(brand)
                .model(model)
                .price(price)
                .mileage(mileage)
                .accident(accident)
                .state(StateE.AVAILABLE)
                .build();

        carService.save(car);
    }

    // 차량 수정
    private static void updateCar() {
        System.out.print("수정할 차량 ID: ");
        int id = getIntInput();
        System.out.print("새 브랜드: ");
        String brand = scanner.nextLine();
        System.out.print("새 모델: ");
        String model = scanner.nextLine();
        System.out.print("새 가격: ");
        double price = getDoubleInput();
        System.out.print("새 주행거리: ");
        double mileage = getDoubleInput();
        System.out.print("새 사고 여부 (예: no, minor, major): ");
        String accident = scanner.nextLine();

        StateE state = selectCarState();

        CarDto car = CarDto.builder()
                .id(id)
                .brand(brand)
                .model(model)
                .price(price)
                .mileage(mileage)
                .accident(accident)
                .state(state)
                .build();

        carService.update(car);
    }

    // 차량 삭제
    private static void deleteCar() {
        System.out.print("삭제할 차량 ID: ");
        int id = getIntInput();

        CarDto car = CarDto.builder().id(id).build();
        carService.delete(car);
    }

    // 차량 상태 선택
    private static StateE selectCarState() {
        System.out.println("차량 상태를 선택하세요:");
        StateE[] states = StateE.values();
        for (int i = 0; i < states.length; i++) {
            System.out.println((i + 1) + ". " + states[i].getKoreanName());
        }
        System.out.print("선택: ");

        int choice = getIntInput();
        if (choice >= 1 && choice <= states.length) {
            return states[choice - 1];
        }
        return StateE.AVAILABLE;
    }

    // 상태별 차량 조회
    private static void findCarByState() {
        StateE state = selectCarState();
        carService.findByState(state);
    }

    // 계약 생성
    private static void createContract() {
        System.out.println("\n=== 새 계약 등록 ===");
        System.out.print("사용자 ID: ");
        int userId = getIntInput();
        System.out.print("직원 ID: ");
        int employeeId = getIntInput();
        System.out.print("차량 ID: ");
        int carId = getIntInput();

        ContractDto contract = ContractDto.builder()
                .userId(userId)
                .employeeId(employeeId)
                .carId(carId)
                .createdAt(LocalDateTime.now())
                .build();

        contractService.save(contract);
    }

    // 사용자별 계약 조회
    private static void findContractByUser() {
        System.out.print("조회할 사용자 ID: ");
        int userId = getIntInput();

        UserDto user = UserDto.builder().id(userId).build();
        contractService.findByUser(user);
    }

    // 직원별 계약 조회
    private static void findContractByEmployee() {
        System.out.print("조회할 직원 ID: ");
        int employeeId = getIntInput();

        EmployeeDto employee = EmployeeDto.builder().id(employeeId).build();
        contractService.findByEmployee(employee);
    }

    // 차량별 계약 조회
    private static void findContractByCar() {
        System.out.print("조회할 차량 ID: ");
        int carId = getIntInput();

        CarDto car = CarDto.builder().id(carId).build();
        contractService.findByCar(car);
    }

    // 안전한 정수 입력
    private static int getIntInput() {
        while (true) {
            try {
                int input = scanner.nextInt();
                scanner.nextLine(); // 개행 문자 제거
                return input;
            } catch (InputMismatchException e) {
                System.out.print("올바른 숫자를 입력해주세요: ");
                scanner.nextLine(); // 잘못된 입력 제거
            }
        }
    }

    // 안전한 실수 입력
    private static double getDoubleInput() {
        while (true) {
            try {
                double input = scanner.nextDouble();
                scanner.nextLine(); // 개행 문자 제거
                return input;
            } catch (InputMismatchException e) {
                System.out.print("올바른 숫자를 입력해주세요: ");
                scanner.nextLine(); // 잘못된 입력 제거
            }
        }
    }
}