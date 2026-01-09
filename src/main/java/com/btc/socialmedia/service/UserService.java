package com.btc.socialmedia.service;

import com.btc.socialmedia.dto.RegisterRequestDto;
import com.btc.socialmedia.dto.UserRequestDto;
import com.btc.socialmedia.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User createUser(UserRequestDto dto);
    List<User> getUsersByNamePrefix(
            String namePrefix,
            int page,
            int size,
            String sortBy,
            String sortDir
    );

    List<User> getAllUsers(int page, int size, String sortDir);
//    Page<User> getAllUsers(int page, int size);
    User getUserById(Long id);
    User updateUser(Long id,UserRequestDto dto);
    void deleteUser(Long id);
    String register(RegisterRequestDto dto);


}
