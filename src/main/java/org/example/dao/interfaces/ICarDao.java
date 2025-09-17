package org.example.dao.interfaces;

import org.example.dto.CarDto;
import org.example.enums.StateE;
import java.util.List;

public interface ICarDao {
    /**
     * 차 정보 저장
     * @param dto 차 정보
     * @return 저장된 차 정보 ID
     * */
     int save(CarDto dto);

    /**
     * 차 정보 수정
     * @param dto 차 정보
     * @return 수정된 차 정보 ID
     * */
     int update(CarDto dto);

    /**
     * 차 정보 삭제
     * @param id 차 ID
     * @return 삭제된 차 정보 ID
     * */
     int delete(int id);

    /**
     * 차 ID로 차 정보 조회
     * @param id
     * @return 차 정보
     */
     CarDto findById(int id);

    /**
     * 모든 차 정보 조회
     * @return 모든 차정보
     */
    List<CarDto> findAll();

    /**
     * 차 판매 가능 여부로 조회
     * @param state 폐차, 판매중, 예약중 등
     * @return 차정보
     */
     List<CarDto> findByState(StateE state);

    /**
     * 해당 브랜드의 차 조회
     * @param brand 차 브랜드
     * @return 차정보
     */
     List<CarDto> findByBrand(String brand);
}
