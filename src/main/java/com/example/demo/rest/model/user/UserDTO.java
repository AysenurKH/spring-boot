package com.example.demo.rest.model.user;

import com.example.demo.service.repository.model.UserEntity;

public record UserDTO(
        Long id,
        String username,
        String email,
        String password) {

    public UserDTO(UserEntity userEntity){
        this(userEntity.getId(), userEntity.getUsername(), userEntity.getEmail(), userEntity.getPassword());
    }
}
