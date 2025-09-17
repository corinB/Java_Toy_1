package org.example.service;

import org.example.dao.EmployeeDao;
import org.example.dao.interfaces.IEmployeeDao;
import org.example.dto.EmployeeDto;
import org.example.service.interfaces.IEmployeeService;

public class EmployeeService implements IEmployeeService {

    private final IEmployeeDao employeeDao = new EmployeeDao();

    @Override
    public void save(EmployeeDto dto) {
        var result = employeeDao.save(dto);
        if(result == -1) {
            System.out.println("❌ 직원 등록에 실패했습니다.\n");
        }else {
            dto.setId(result);
            System.out.println("✅ 직원이 성공적으로 등록되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void update(EmployeeDto dto) {
        var result = employeeDao.update(dto);
        if(result == -1) {
            System.out.println("❌ 직원 정보 수정에 실패했습니다.\n");
        }else {
            System.out.println("✅ 직원 정보가 성공적으로 수정되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public  void delete(EmployeeDto dto) {
        var result = employeeDao.delete(dto.getId());
        if(result == -1) {
            System.out.println("❌ 직원 삭제에 실패했습니다.\n");
        }else {
            System.out.println("✅ 직원이 성공적으로 삭제되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void findById(int id) {
        var result = employeeDao.findById(id);
        if(result == null) {
            System.out.println("❌ 해당 ID의 직원을 찾을 수 없습니다.\n");
        }else {
            System.out.println("🔍 직원 조회 결과");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(result);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void findAll() {
        var result = employeeDao.findAll();

        if(result.isEmpty()) {
            System.out.println("❌ 등록된 직원이 없습니다.\n");
        }else {
            System.out.println("📋 전체 직원 목록 (총 " + result.size() + "명)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(EmployeeDto dto : result) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByName(String name) {
        var result = employeeDao.findByName(name);

        if(result.isEmpty()) {
            System.out.println("❌ '" + name + "' 이름의 직원을 찾을 수 없습니다.\n");
        }else {
            System.out.println("🔍 이름으로 검색: '" + name + "' (" + result.size() + "명 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(EmployeeDto dto : result) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByPhoneNum(String phoneNum) {
        var result = employeeDao.findByPhoneNum(phoneNum);

        if(result.isEmpty()) {
            System.out.println("❌ '" + phoneNum + "' 번호의 직원을 찾을 수 없습니다.\n");
        }else {
            System.out.println("📞 전화번호로 검색: " + phoneNum + " (" + result.size() + "명 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(EmployeeDto dto : result) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }
}
