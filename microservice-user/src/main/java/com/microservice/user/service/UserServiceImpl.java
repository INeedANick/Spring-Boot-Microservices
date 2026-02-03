package com.microservice.user.service;

import com.microservice.user.dto.UserDto;
import com.microservice.user.entities.User;
import com.microservice.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserDto> findAll() {
        return ((List<User>) userRepository.findAll())
                .stream()
                .map(user -> new UserDto(
                        user.getId(),
                        user.getName(),
                        user.getLastname(),
                        user.getShippingAddress(),
                        user.getPhoneNumber(),
                        user.getEmail()
                )).toList();
    }

    @Override
    public Optional<UserDto> findById(Long id) {
        return userRepository.findById(id)
                .map(user -> new UserDto(
                        user.getId(),
                        user.getName(),
                        user.getLastname(),
                        user.getShippingAddress(),
                        user.getPhoneNumber(),
                        user.getEmail()
                ));
    }

    @Override
    public void save(User user) {
        userRepository.save(user);
    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}
