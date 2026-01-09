package com.btc.socialmedia.dto;

import com.btc.socialmedia.entity.Post;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserReportDto {
    private Long userId;
    private String userName;
    private String userEmail;
    private LocalDateTime userCreatedAt;
    private Boolean userLoggedIn;
    private String userGender;
    private String userAccountType;
    private String userPhoto;
    private String userOpted;
    private List<PostReportDto> posts;

    // getters & setters
}

