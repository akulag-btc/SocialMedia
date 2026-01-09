package com.btc.socialmedia;

import com.btc.socialmedia.dto.RegisterRequestDto;
import com.btc.socialmedia.entity.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SocialMediaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SocialMediaApplication.class, args);
    }

}


//@Override
//public String register(RegisterRequestDto dto) {
//
//    if (userRepository.existsByUserEmail(dto.getUserEmail())) {
//        return "USER_ALREADY_EXISTS";
//    }
//
//    //  New user → register
//    User user = new User();
//    user.setUserName(dto.getUserName());
//    user.setUserEmail(dto.getUserEmail());
//    user.setUserPassword(dto.getUserPassword());
//
//    userRepository.save(user);
//
//    return "USER_REGISTERED_SUCCESSFULLY";
//}