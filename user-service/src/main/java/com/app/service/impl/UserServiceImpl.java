package com.app.service.impl;

import com.app.dto.request.UserDto;
import com.app.dto.response.ApiResponseDto;
import com.app.exceptions.ServiceLogicException;
import com.app.exceptions.UserNotFoundException;
import com.app.model.User;
import com.app.repository.UserRepository;
import com.app.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User updateUser(String username, String id) {
        return userRepository.save(userRepository.findById(id).get());
    }

    @Override
    public Boolean deleteById(String id) {
        return null;//userRepository.deleteById(id);
    }

    @Override
    public ResponseEntity<ApiResponseDto<?>> existsUserById(String userId) throws ServiceLogicException {
        try {
            return ResponseEntity.ok(ApiResponseDto.builder()
                    .isSuccess(true)
                    .response(userRepository.existsById(userId))
                    .message("User exists.")
                    .build());
        }catch(Exception e) {
            log.error(e.getMessage());
            throw new ServiceLogicException("Something went wrong. Try gain later!");
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto<?>> getUserById(String id) throws ServiceLogicException, UserNotFoundException {
        try {
            if (userRepository.existsById(id)) {
                return ResponseEntity.ok(ApiResponseDto.builder()
                        .isSuccess(true)
                        .response(userToUserDto(Objects.requireNonNull(userRepository.findById(id).orElse(null))))
                        .build());
            }
        }catch(Exception e) {
            log.error(e.getMessage());
            throw new ServiceLogicException("Something went wrong. Try gain later!");
        }
        throw new UserNotFoundException("User not found with id " + id);
    }

    private UserDto userToUserDto(User user) {
        return UserDto.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .build();
    }

}
