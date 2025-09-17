package org.example.service;

import org.example.dao.CarDao;
import org.example.dao.ContractDao;
import org.example.dao.interfaces.ICarDao;
import org.example.dao.interfaces.IContractDao;
import org.example.dto.CarDto;
import org.example.dto.ContractDto;
import org.example.dto.EmployeeDto;
import org.example.dto.UserDto;
import org.example.enums.StateE;
import org.example.service.interfaces.IContractService;

public class ContractService implements IContractService {
    private final IContractDao contractDao = new ContractDao();
    private final ICarDao carDao = new CarDao();

    @Override
    public void findAll() {
        var list = contractDao.findAll();

        if(list.isEmpty()) {
            System.out.println("❌ 등록된 계약이 없습니다.\n");
        } else {
            System.out.println("📜 전체 계약 목록 (총 " + list.size() + "건)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(ContractDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByUser(UserDto user) {
        var list = contractDao.findByUser(user);

        if(list.isEmpty()) {
            System.out.println("❌ 사용자 ID " + user.getId() + "의 계약을 찾을 수 없습니다.\n");
        } else {
            System.out.println("🔍 사용자별 계약 조회 (ID: " + user.getId() + ", " + list.size() + "건 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(ContractDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByEmployee(EmployeeDto employee) {
        var list = contractDao.findByEmployee(employee);

        if(list.isEmpty()) {
            System.out.println("❌ 직원 ID " + employee.getId() + "의 계약을 찾을 수 없습니다.\n");
        } else {
            System.out.println("🔍 직원별 계약 조회 (ID: " + employee.getId() + ", " + list.size() + "건 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(ContractDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByYear(String year) {
        var list = contractDao.findByYear(year);

        if(list.isEmpty()) {
            System.out.println("❌ " + year + "년도의 계약을 찾을 수 없습니다.\n");
        } else {
            System.out.println("📅 년도별 계약 조회: " + year + "년 (" + list.size() + "건 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(ContractDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByYearMonth(String yearMonth) {
        var list = contractDao.findByYearMonth(yearMonth);

        if(list.isEmpty()) {
            System.out.println("❌ " + yearMonth + "의 계약을 찾을 수 없습니다.\n");
        } else {
            System.out.println("📅 월별 계약 조회: " + yearMonth + " (" + list.size() + "건 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(ContractDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByYearMonthDay(String yearMonthDay) {
        var list = contractDao.findByYearMonthDay(yearMonthDay);

        if(list.isEmpty()) {
            System.out.println("❌ " + yearMonthDay + "일자의 계약을 찾을 수 없습니다.\n");
        } else {
            System.out.println("📅 일자별 계약 조회: " + yearMonthDay + " (" + list.size() + "건 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(ContractDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findById(int id) {
        var dto = contractDao.findById(id);

        if(dto == null) {
            System.out.println("❌ 해당 ID의 계약을 찾을 수 없습니다.\n");
        } else {
            System.out.println("🔍 계약 조회 결과");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }

    }

    @Override
    public void findByCar(CarDto car) {
        var dto = contractDao.findByCar(car);

        if(dto == null) {
            System.out.println("❌ 차량 ID " + car.getId() + "의 계약을 찾을 수 없습니다.\n");
        } else {
            System.out.println("🔍 차량별 계약 조회 (ID: " + car.getId() + ")");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void save(ContractDto dto) {
        if(!checkCarState(dto.getCarId())) {
            return;
        }

        var result = contractDao.save(dto);

        if(result == -1) {
            System.out.println("❌ 계약 등록에 실패했습니다.\n");
        }else {
            var car = getCarDto(dto.getCarId());
            car.setState(StateE.SOLD);
            int cResult = carDao.update(car);

            if(cResult == -1) {
                System.out.println("❌ 계약 등록에 실패했습니다. (차량 상태 업데이트 실패)\n");
                contractDao.delete(result);
                return;
            }

            dto.setId(result);
            System.out.println("✅ 계약이 성공적으로 등록되었습니다!");
            System.out.println("🚗 차량 상태가 '판매완료'로 자동 변경되었습니다.");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void update(ContractDto dto) {
        System.out.println("📝 계약 수정 요청이 거부되었습니다.");
        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
        System.out.println("🚫 계약서는 법적 구속력이 있는 문서로 수정이 불가능합니다.");
        System.out.println("💡 새로운 계약을 체결하시기 바랍니다.");
        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
    }

    @Override
    public void delete(int id) {
        System.out.println("🗑️ 계약 삭제 요청이 거부되었습니다.");
        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
        System.out.println("🚫 계약서는 영구 보존 문서로 삭제가 불가능합니다.");
        System.out.println("💡 계약 이력은 법적 증빙을 위해 보관됩니다.");
        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
    }


    private boolean checkCarState(int carId) {
        var car = carDao.findById(carId);

        if(car.getState() == StateE.AVAILABLE) {
            return true;
        }

        System.out.println("❌ " + car.getState().getKoreanName() + " 상태인 차량이라 구매가 불가능합니다.\n");
        return  false;
    }

    private CarDto getCarDto(int carId) {
        return carDao.findById(carId);
    }
}
