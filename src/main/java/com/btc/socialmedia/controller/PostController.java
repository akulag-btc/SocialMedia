package com.btc.socialmedia.controller;

import com.btc.socialmedia.dto.PostRequestDto;
import com.btc.socialmedia.dto.PostResponseDto;
import com.btc.socialmedia.entity.Post;
import com.btc.socialmedia.service.PostService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@Tag(name = "Post API", description = "CRUD operations for Blog Posts")
public class PostController {

    private final PostService postService;

    // ✅ Constructor Injection
    public PostController(PostService postService) {
        this.postService = postService;
    }

    // ✅ Get all posts of a specific user (with pagination & sorting)
    @GetMapping("/user/{userId}")
    public List<PostResponseDto> getAllPostsByUserId(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        return postService.getAllByUserId(userId, page, size, sortDir);
    }


    // ✅ Get all posts (pagination & sorting)
    @GetMapping
    public List<PostResponseDto> getAllPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        return postService.getAllPosts(page, size, sortDir);
    }

    //  Create post for a user
    @PostMapping("/user/{userId}")
    public PostResponseDto createPost(
            @PathVariable Long userId,
            @RequestBody PostRequestDto dto
    ) {
        return postService.createPost(userId, dto);
    }

    //  Update post (only owner can update)
    @PutMapping("/{postId}/user/{userId}")
    public PostResponseDto updatePost(
            @PathVariable Long postId,
            @PathVariable Long userId,
            @RequestBody PostRequestDto dto
    ) {
        return postService.updatePost(postId, userId, dto);
    }

    // ✅ Delete post (only owner can delete)
    @DeleteMapping("/{postId}/user/{userId}")
    public ResponseEntity<Void> deletePost(
            @PathVariable Long postId,
            @PathVariable Long userId
    ) {
        postService.deletePost(postId, userId);
        return ResponseEntity.noContent().build();
    }
}



