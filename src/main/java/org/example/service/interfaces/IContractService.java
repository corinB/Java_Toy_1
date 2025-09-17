package org.example.service.interfaces;

import org.example.dto.CarDto;
import org.example.dto.ContractDto;
import org.example.dto.EmployeeDto;
import org.example.dto.UserDto;

public interface IContractService {
    void findAll();
    void findByUser(UserDto user);
    void findByEmployee(EmployeeDto employee);
    void findByYear(String year);
    void findByYearMonth(String yearMonth);
    void findByYearMonthDay(String yearMonthDay);
    void findById(int id);
    void findByCar(CarDto car);
    void save(ContractDto dto);
    void update(ContractDto dto);
    void delete(int id);
}
