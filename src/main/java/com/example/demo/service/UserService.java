package com.example.demo.service;

import com.example.demo.rest.exceptions.user.UserNotFoundException;
import com.example.demo.rest.model.user.UserDTO;
import com.example.demo.service.repository.UserRepository;
import com.example.demo.service.repository.model.UserEntity;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class UserService  {

    private final UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserEntity> getAllUsers(){
        List<UserEntity> allUsers = userRepository.findAll();
        return allUsers;
    }

    public UserEntity getUserById(Long id){
        Optional<UserEntity> optionalUserEntity = userRepository.findById(id);
        UserEntity userEntity = optionalUserEntity.orElseThrow( () -> new UserNotFoundException(id));
        return  userEntity;

    }

    public void deleteUserById(Long id){
        if(!userRepository.existsById(id)){
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }

    public void deleteAllUsers(){
        userRepository.deleteAll();
    }
}
