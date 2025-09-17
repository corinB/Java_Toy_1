package org.example.service;

import org.example.dao.UserDao;
import org.example.dao.interfaces.IUserDao;
import org.example.dto.UserDto;
import org.example.service.interfaces.IUserService;

public class UserService implements IUserService {
    private IUserDao userDao = new UserDao();

    @Override
    public void save(UserDto dto) {
        var result = userDao.save(dto);
        if(result == -1) {
            System.out.println("❌ 사용자 등록에 실패했습니다.\n");
        }else {
            dto.setId(result);
            System.out.println("✅ 사용자가 성공적으로 등록되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void update(UserDto dto) {
        var result = userDao.update(dto);
        if(result == -1) {
            System.out.println("❌ 사용자 정보 수정에 실패했습니다.\n");
        }else {
            System.out.println("✅ 사용자 정보가 성공적으로 수정되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public  void delete(UserDto dto) {
        var result = userDao.delete(dto.getId());
        if(result == -1) {
            System.out.println("❌ 사용자 삭제에 실패했습니다.\n");
        }else {
            System.out.println("✅ 사용자가 성공적으로 삭제되었습니다!");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(dto);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void findById(int id) {
        var result = userDao.findById(id);
        if(result == null) {
            System.out.println("❌ 해당 ID의 사용자를 찾을 수 없습니다.\n");
        }else {
            System.out.println("🔍 사용자 조회 결과");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.println(result);
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════\n");
        }
    }

    @Override
    public void findAll() {
        var result = userDao.findAll();

        if(result.isEmpty()) {
            System.out.println("❌ 등록된 사용자가 없습니다.\n");
        }else {
            System.out.println("📋 전체 사용자 목록 (총 " + result.size() + "명)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(UserDto dto : result) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByName(String name) {
        var result = userDao.findByName(name);

        if(result.isEmpty()) {
            System.out.println("❌ '" + name + "' 이름의 사용자를 찾을 수 없습니다.\n");
        }else {
            System.out.println("🔍 이름으로 검색: '" + name + "' (" + result.size() + "명 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(UserDto dto : result) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }
    }

    @Override
    public void findByPhoneNum(String phoneNum) {
        var result = userDao.findByPhoneNum(phoneNum);

        if(result.isEmpty()) {
            System.out.println("❌ '" + phoneNum + "' 번호의 사용자를 찾을 수 없습니다.\n");
        }else {
            System.out.println("📞 전화번호로 검색: " + phoneNum + " (" + result.size() + "명 발견)");
            System.out.println("═══════════════════════════════════════════════════════════════════════════════════════════════════════════════");
            for(UserDto dto : result) {
                System.out.println(dto);
                System.out.println("───────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            }
            System.out.println("✅ 조회 완료\n");
        }

    }
}

class tttt{
    public static void main(String[] args) {
//        var me = UserDto.builder()
//                .name("백종현")
//                .phoneNum("010-4686-1679")
//                .build();

        var service = new UserService();

//        service.save(me);

        service.findByPhoneNum("010-9006-9854");

        service.findByName("john");

        service.findById(11);
    }
}