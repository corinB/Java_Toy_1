package org.example.dao.interfaces;

import org.example.dto.EmployeeDto;

import java.util.List;

public interface IEmployeeDao {
    /**
     * 모든 직원 정보 조회
     * @return 직원 리스트
     */
    public List<EmployeeDto> findAll();

    /**
     * id로 직원 정보 조회
     * @param id 직원 id
     * @return 직원 정보
     */
    public EmployeeDto findById(int id);

    /**
     * 이름으로 직원 정보 조회
     * @param name 직원 이름
     * @return 직원 리스트
     */
    public List<EmployeeDto> findByName(String name);

    /**
     * 폰번호로 직원 정보 조회
     * @param phoneNum 폰번호
     * @return 직원 리스트
     */
    public List<EmployeeDto> findByPhoneNum(String phoneNum);

    /**
     * 직원 정보 저장
     * @param dto 직원 정보
     * @return 성공시 직원 id
     */
    public int save(EmployeeDto dto);

    /**
     * 직원 정보 수정
     * @param dto 직원 정보
     * @return 성공시 직원 id
     */
    public int update(EmployeeDto dto);

    /**
     * 직원id로 정보 저장
     * @param id 직원id
     * @return 성공시 직원 id
     */
    public int delete(int id);
}
