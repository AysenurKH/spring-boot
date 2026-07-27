package com.example.demo.rest.controller;

import com.example.demo.rest.model.user.CreateUserRequestBody;
import com.example.demo.rest.model.user.UpdateUserRequestBody;
import com.example.demo.rest.model.user.UserDTO;
import com.example.demo.service.UserService;
import com.example.demo.service.repository.model.UserEntity;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.ResponseEntity.status;

@RequestMapping("/users")
@RestController
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, PasswordEncoder passwordEncoder){
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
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
    @PostMapping
    public ResponseEntity<UserDTO> addUser(@RequestBody @Valid CreateUserRequestBody createUserRequestBody){
        String hashedPassword = passwordEncoder.encode(createUserRequestBody.getPassword());
        createUserRequestBody.setPassword(hashedPassword);
        UserEntity userEntity = userService.addUser(createUserRequestBody);
        UserDTO userDTO = new UserDTO(userEntity);
        return status(201).body(userDTO);
    }
    // PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@RequestBody UpdateUserRequestBody updateUserRequestBody, @PathVariable Long id){
        String hashedPassword = passwordEncoder.encode(updateUserRequestBody.getPassword());
        updateUserRequestBody.setPassword(hashedPassword);
        UserEntity updatedUser = userService.updateUser(updateUserRequestBody, id);
        UserDTO userDTO = new UserDTO(updatedUser);
        return status(200).body(userDTO);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> replaceUser(@RequestBody @Valid CreateUserRequestBody createUserRequestBody, @PathVariable Long id){
        UserEntity updatedUser = userService.replaceUser(createUserRequestBody, id);
        UserDTO userDTO = new UserDTO(updatedUser);
        return status(200).body(userDTO);
    }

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
