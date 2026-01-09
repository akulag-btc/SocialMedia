package com.btc.socialmedia.dto;

import lombok.Data;

@Data
public class PostResponseDto {

    private Long id;
    private String title;
    private String content;

    private UserRequestDto author;
}

