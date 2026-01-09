
package com.btc.socialmedia.controller;

import com.btc.socialmedia.dto.LoginRequestDto;
import com.btc.socialmedia.service.LoginService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Login API", description = "User needs to login here.")
public class LoginController {

    private final LoginService loginService;
@Autowired
    // ✅ Constructor Injection
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDto dto) {
        return loginService.login(dto);
    }

    @PostMapping("/logout/{userId}")
    public String logout(@PathVariable Long userId) {
        loginService.logout(userId);
        return "Logged out successfully";
    }
}

