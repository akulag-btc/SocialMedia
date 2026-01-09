package com.btc.socialmedia.service;

import com.btc.socialmedia.dto.LoginRequestDto;

public interface LoginService {
    // Login user using email & password
    String login(LoginRequestDto dto);

    // Logout user using userId
    void logout(Long userId);
}
