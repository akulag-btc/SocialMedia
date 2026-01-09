package com.btc.socialmedia.service;

import com.btc.socialmedia.dto.PostRequestDto;
import com.btc.socialmedia.dto.PostResponseDto;
import com.btc.socialmedia.entity.Post;

import java.util.List;

public interface PostService {
    // dto first
    List<PostResponseDto> getAllByUserId(Long userId, int page, int size, String sortDir);

    PostResponseDto createPost(Long userId, PostRequestDto dto);

    

    List<PostResponseDto> getAllPosts(int page, int size, String sortDir);
    PostResponseDto updatePost(Long postId, Long userId, PostRequestDto dto);


    void deletePost(Long postId, Long userId);

}
