package com.microservice.user.service;

import com.microservice.user.dto.UserDto;
import com.microservice.user.entities.User;

import java.util.List;
import java.util.Optional;

public interface IUserService {

    List<UserDto> findAll();
    Optional<UserDto> findById(Long id);
    void save(User user);
    void deleteById(Long id);
}
