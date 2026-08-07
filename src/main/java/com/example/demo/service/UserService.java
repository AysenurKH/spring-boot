package com.example.demo.service;

import com.example.demo.rest.exceptions.AllFieldsOfRequestBodyEmptyException;
import com.example.demo.rest.exceptions.user.DuplicateUserByEmailException;
import com.example.demo.rest.exceptions.user.DuplicateUserByUsernameException;
import com.example.demo.rest.exceptions.user.UserNotFoundException;
import com.example.demo.rest.model.user.CreateUserRequestBody;
import com.example.demo.rest.model.user.UpdateUserRequestBody;
import com.example.demo.service.repository.UserRepository;
import com.example.demo.service.repository.model.UserEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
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

    public UserEntity addUser(CreateUserRequestBody user){

        //check for duplicate by email and username
        if(userRepository.existsByUsername(user.getUsername())){
            throw new DuplicateUserByUsernameException(user.getUsername());
        }

        if(userRepository.existsByEmail(user.getEmail())){
            throw new DuplicateUserByEmailException(user.getEmail());
        }

        UserEntity userEntity = new UserEntity(user);
        return userRepository.save(userEntity);
    }

    public UserEntity replaceUser(CreateUserRequestBody newUserCreateUserRequestBody, Long oldUserId){
        Optional<UserEntity> optionalUserEntity = userRepository.findById(oldUserId);
        UserEntity userEntity = optionalUserEntity.orElseThrow(() -> new UserNotFoundException(oldUserId));

        String hashedPassword = passwordEncoder.encode(newUserCreateUserRequestBody.getPassword());
        newUserCreateUserRequestBody.setPassword(hashedPassword);

        userEntity.setUsername(newUserCreateUserRequestBody.getUsername());
        userEntity.setEmail(newUserCreateUserRequestBody.getEmail());
        userEntity.setPassword(hashedPassword);

        // userEntity is updated:
        userRepository.save(userEntity);
        return  userEntity;
    }

    public UserEntity updateUser(UpdateUserRequestBody newUserFields, Long id) {
        Optional<UserEntity> optionalUser = userRepository.findById(id);
        UserEntity userEntity = optionalUser.orElseThrow(() -> new UserNotFoundException(id));

        // all fields in req. body are omitted:
        if(newUserFields.getUsername() == null &&
        newUserFields.getEmail() == null &&
        newUserFields.getPassword() == null){
            throw new AllFieldsOfRequestBodyEmptyException();
        }

        // check for null values in the request body:
        if(newUserFields.getUsername() != null){
            userEntity.setUsername(newUserFields.getUsername());
        }
        if(newUserFields.getPassword() != null){
            // hash password:
            String hashedPassword = passwordEncoder.encode(newUserFields.getPassword());
            userEntity.setPassword(hashedPassword);
        }
        if(newUserFields.getEmail() != null){
            userEntity.setEmail(newUserFields.getEmail());
        }

        //save the updated entity to DB:
        userRepository.save(userEntity);
        return userEntity;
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


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Username not found: " + username));
        /*
        This is Spring Security's built-in user
         */
        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                //.roles(user.getRole())
                .build();
    }
}
