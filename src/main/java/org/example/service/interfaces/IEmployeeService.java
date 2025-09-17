package org.example.service.interfaces;

import org.example.dto.EmployeeDto;

public interface IEmployeeService {
    void findAll();
    void findById(int id);
    void findByName(String name);
    void findByPhoneNum(String phoneNum);
    void save(EmployeeDto dto);
    void update(EmployeeDto dto);
    void delete(EmployeeDto dto);
}
