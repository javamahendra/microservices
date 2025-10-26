package com.app.service;

import com.app.dto.response.ApiResponseDto;
import com.app.exceptions.ServiceLogicException;
import com.app.exceptions.UserNotFoundException;
import com.app.model.User;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserService {

    public User createUser(User user);
    public List<User> getAllUsers();
    //public User getUserById(String id);
    public User getUserByEmail(String email);
    public User updateUser(String username, String id);
    public Boolean deleteById(String id);

    ResponseEntity<ApiResponseDto<?>> existsUserById(String userId) throws ServiceLogicException;

    ResponseEntity<ApiResponseDto<?>> getUserById(String id) throws ServiceLogicException, UserNotFoundException;

}
