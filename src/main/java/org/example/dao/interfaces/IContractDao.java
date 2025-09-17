package org.example.dao.interfaces;

import org.example.dto.CarDto;
import org.example.dto.ContractDto;
import org.example.dto.EmployeeDto;
import org.example.dto.UserDto;

import java.util.List;

public interface IContractDao {

    /**
     * 모든 계약 조회
     * @return 계약 리스트
     */
    List<ContractDto> findAll();

    /**
     * 사용자로 계약 조회
     * @param user 사용자 정보
     * @return 계약 리스트
     */
    List<ContractDto> findByUser(UserDto user);

    /**
     * 담당 직원으로 계약 조회
     * @param employee 담당 직원 정보
     * @return 계약 리스트
     */
    List<ContractDto> findByEmployee(EmployeeDto employee);

    /**
     * 연도별 게약 조회
     * @param year 연도
     * @return 계약 리스트
     */
    List<ContractDto> findByYear(String year);

    /**
     * 연도-월 별 계약 조회
     * @param yearMonth 연도-월
     * @return 계약 리스트
     */
    List<ContractDto> findByYearMonth(String yearMonth);

    /**
     * 연도-월-일 별 계약 조회
     * @param yearMonthDay 연도-월-일
     * @return 계약 리스트
     */
    List<ContractDto> findByYearMonthDay(String yearMonthDay);

    /**
     * id로 계약 조회
     * @param id 계약 id
     * @return 계약 정보
     */
    ContractDto findById(int id);

    /**
     * 차정보로 계약 조회
     * @param car 차정보
     * @return 계약정보
     */
    ContractDto findByCar(CarDto car);

    /**
     * 계약 정보 저장
     * @param dto 계약 정보
     * @return 성공 시 id 반환
     */
    int save(ContractDto dto);

    /**
     * 계약 정보 수정
     * @param dto 계약 정보
     * @return 서공시 id 반환
     */
    int update(ContractDto dto);

    /**
     * id로 계약 정보 삭제
     * @param id 계약 id
     * @return 성공 시 id 반환
     */
    int delete(int id);
}
