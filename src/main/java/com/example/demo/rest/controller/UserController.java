package com.example.demo.rest.controller;

import com.example.demo.rest.model.user.UserDTO;
import com.example.demo.service.UserService;
import com.example.demo.service.repository.model.UserEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.ResponseEntity.status;

@RequestMapping("/users")
@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        List<UserEntity> lisOfAllUsers = userService.getAllUsers();
        List<UserDTO> dtoList = new ArrayList<>();
        for(UserEntity userEntityObject : lisOfAllUsers){
            UserDTO userDTO = new UserDTO(userEntityObject);
            dtoList.add(userDTO);
        }
        return status(200).body(dtoList);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id){
        UserEntity userEntity = userService.getUserById(id);
        UserDTO userDTO = new UserDTO(userEntity);
        return status(200).body(userDTO);
    }

    // POST
    // PATCH
    // PUT

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id){
        userService.deleteUserById(id);
        return status(204).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllUsers(){
        userService.deleteAllUsers();
        return status(204).build();
    }

}
