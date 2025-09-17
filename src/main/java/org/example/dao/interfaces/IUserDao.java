package org.example.dao.interfaces;

import org.example.dto.UserDto;

import java.util.List;

public interface IUserDao {
    /**
     * 모든 유저 조회
     * @return List<UserDto>
     */
    List<UserDto> findAll();

    /**
     * id로 유저 조회
     * @param id 유저id
     * @return UserDto
     */
    UserDto findById(int id);

    /**
     * 이름으로 유저 조회
     * @param name 이름
     * @return List<UserDto>
     */
    List<UserDto> findByName(String name);

    /**
     * 전화번호로 유저 조회
     * @param phoneNum 전화번호
     * @return List<UserDto>
     */
    List<UserDto> findByPhoneNum(String phoneNum);

    /**
     * 유저 저장
     * @param dto 유저
     * @return 성공 시 id 반환
     */
    int save(UserDto dto);

    /**
     * 유저 수정
     * @param dto 유저
     * @return 성공 시 id 반환
     */
    int update(UserDto dto);

    /**
     * 유저 삭재
     * 얘만 왜 dto냐면 내맘임
     * @param dto 유저
     * @return 성공 시 id 반환
     */
    int delete(int userId);
}
