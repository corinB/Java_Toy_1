package org.example.service.interfaces;

import org.example.dto.UserDto;

import java.util.List;

public interface IUserService {
    void save(UserDto dto);
    void update(UserDto dto);
    void delete(UserDto dto);
    void findById(int id);
    void findAll();
    void findByName(String name);
    void findByPhoneNum(String phoneNum);
}
