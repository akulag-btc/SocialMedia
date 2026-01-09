package com.btc.socialmedia.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequestDto {


    @NotBlank(message = "Username cannot be empty")
    private String userName;
    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Email should be valid")
    private String userEmail;
    private String userPassword;
    private Boolean userLoggedIn;
    private String userGender;
    private String userPhoto;
    private String userAccountType;
    private String userOpted;
}
