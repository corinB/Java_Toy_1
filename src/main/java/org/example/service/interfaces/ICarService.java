package org.example.service.interfaces;

import org.example.dto.CarDto;
import org.example.enums.StateE;

public interface ICarService {
    /**
     * 모든 차량 조회
     */
    void findAll();

    /**
     * id로 차량 조회
     * @param id
     */
    void findById(int id);

    /**
     * brand로 차량 조회
     * @param brand
     */
    void findByBrand(String brand);

    /**
     * state로 차량 조회
     * @param state
     */
    void findByState(StateE state);

    /**
     * 차량 추가
     * @param dto
     */
    void save(CarDto dto);

    /**
     * 차량 수정
     * @param dto
     */
    void update(CarDto dto);

    /**
     * 차량 삭제
     * @param dto
     */
    void delete(CarDto dto);
}
