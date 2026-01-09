package com.btc.socialmedia.service.impl;

import com.btc.socialmedia.dto.LoginRequestDto;
import com.btc.socialmedia.entity.User;
import com.btc.socialmedia.exception.InvalidInptException;
import com.btc.socialmedia.exception.UnauthorizedLoginException;
import com.btc.socialmedia.repository.UserRepository;
import com.btc.socialmedia.service.LoginService;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {
    private final UserRepository userRepository;
    public LoginServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String login(LoginRequestDto dto) {

        User user = userRepository.findByUserEmail(dto.getEmail())
                .orElseThrow(() -> new InvalidInptException("Invalid email"));

        if (!user.getUserPassword().equals(dto.getPassword())) {
            throw new InvalidInptException("Invalid password");
        }

        if (user.getUserLoggedIn()) {
            throw new UnauthorizedLoginException("User already logged in from another device");
        }

        user.setUserLoggedIn(true);
        userRepository.save(user);

        return "Login successful for userId: " + user.getUserId();
    }

    @Override
    public void logout(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUserLoggedIn(false);
        userRepository.save(user);
    }
}
