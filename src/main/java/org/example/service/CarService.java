package org.example.service;

import org.example.dao.CarDao;
import org.example.dao.interfaces.ICarDao;
import org.example.dto.CarDto;
import org.example.enums.StateE;
import org.example.service.interfaces.ICarService;

public class CarService implements ICarService {

    private final ICarDao carDao = new CarDao();

    @Override
    public void findAll() {
        var list = carDao.findAll();

        if(list.isEmpty()) {
            System.out.println("❌ 등록된 차량이 없습니다.\n");
        } else {
            System.out.println("🚗 전체 차량 목록 (총 " + list.size() + "대)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for (CarDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findById(int id) {
        var dto = carDao.findById(id);

        if(dto == null) {
            System.out.println("❌ 해당 ID의 차량을 찾을 수 없습니다.\n");
        } else {
            System.out.println("🔍 차량 조회 결과");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void findByBrand(String brand) {
        var list = carDao.findByBrand(brand);

        if(list.isEmpty()) {
            System.out.println("❌ '" + brand + "' 브랜드의 차량을 찾을 수 없습니다.\n");
        } else {
            System.out.println("🔍 브랜드로 검색: '" + brand + "' (" + list.size() + "대 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(CarDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByState(StateE state) {
        var list = carDao.findByState(state);

        if(list.isEmpty()) {
            System.out.println("❌ '" + state.getKoreanName() + "' 상태의 차량이 없습니다.\n");
        } else {
            System.out.println("🔍 상태로 검색: '" + state.getKoreanName() + "' (" + list.size() + "대 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(CarDto dto : list) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void save(CarDto dto) {
        var result = carDao.save(dto);

        if(result == -1) {
            System.out.println("❌ 차량 등록에 실패했습니다.\n");
        }else {
            dto.setId(result);
            System.out.println("✅ 차량이 성공적으로 등록되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void update(CarDto dto) {
        var reslt = carDao.update(dto);
        if(reslt == -1) {
            System.out.println("❌ 차량 정보 수정에 실패했습니다.\n");
        }else {
            System.out.println("✅ 차량 정보가 성공적으로 수정되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void delete(CarDto dto) {
        var result = carDao.delete(dto.getId());
        if(result == -1) {
            System.out.println("❌ 차량 삭제에 실패했습니다.\n");
        }else {
            System.out.println("✅ 차량이 성공적으로 삭제되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }

    }
}


class TtT{
    public static void main(String[] args) {
        var carService = new CarService();

        carService.findAll();
        carService.findByBrand("BMW");
        carService.findByState(StateE.AVAILABLE);
    }
}