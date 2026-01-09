package com.btc.socialmedia.service.impl;

import com.btc.socialmedia.dto.*;
import com.btc.socialmedia.entity.Post;
import com.btc.socialmedia.entity.User;
import com.btc.socialmedia.exception.PostIsEmptyException;
import com.btc.socialmedia.exception.PostNotFoundException;
import com.btc.socialmedia.exception.UnauthorizedException;
import com.btc.socialmedia.exception.UserNotFoundException;
import com.btc.socialmedia.repository.PostRepository;
import com.btc.socialmedia.repository.UserRepository;
import com.btc.socialmedia.service.PostService;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    // ✅ Constructor Injection (BEST PRACTICE)
    public PostServiceImpl(PostRepository postRepository,
                           UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<PostResponseDto> getAllByUserId(
            Long userId,
            int page,
            int size,
            String sortDir
    ) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by("postCreatedAt").descending()
                : Sort.by("postCreatedAt").ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Post> pageResult =
                postRepository.findByUserUserId(userId, pageable);

        // 👇 PASTE THE SAME CODE HERE
        return pageResult.getContent().stream().map(post -> {

            PostResponseDto dto = new PostResponseDto();
            dto.setId(post.getPostId());
            dto.setTitle(post.getPostTitle());
            dto.setContent(post.getPostContent());

            UserRequestDto userDto = new UserRequestDto();
            userDto.setUserName(post.getUser().getUserName());
            userDto.setUserEmail(post.getUser().getUserEmail());

            dto.setAuthor(userDto);

            return dto;

        }).toList();
    }



    @Override
    public List<PostResponseDto> getAllPosts(int page, int size, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by("postCreatedAt").descending()
                : Sort.by("postCreatedAt").ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Post> pageResult = postRepository.findAll(pageable);

        // 👇 PASTE THE CODE HERE (AS RETURN)
        return pageResult.getContent().stream().map(post -> {

            PostResponseDto dto = new PostResponseDto();
            dto.setId(post.getPostId());
            dto.setTitle(post.getPostTitle());
            dto.setContent(post.getPostContent());

            UserRequestDto userDto = new UserRequestDto();
            userDto.setUserName(post.getUser().getUserName());
            userDto.setUserEmail(post.getUser().getUserEmail());

            dto.setAuthor(userDto);

            return dto;

        }).toList();
    }


    @Override
    public PostResponseDto createPost(Long userId, PostRequestDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = new Post();
        post.setPostTitle(dto.getTitle());
        post.setPostContent(dto.getContent());
        post.setUser(user);
        post.setPostCreatedAt(LocalDateTime.now());
        post.setPostUpdatedAt(LocalDateTime.now());

        Post savedPost = postRepository.save(post);

        return mapToResponse(savedPost);
    }

    @Override
    public PostResponseDto updatePost(Long postId, Long userId, PostRequestDto dto) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        if (!post.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Not authorized user");
        }

        post.setPostTitle(dto.getTitle());
        post.setPostContent(dto.getContent());
        post.setPostUpdatedAt(LocalDateTime.now());

        Post updatedPost = postRepository.save(post);

        return mapToResponse(updatedPost);
    }


    @Override
    public void deletePost(Long postId, Long userId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() ->
                        new PostNotFoundException("Post not found with id " + postId)
                );

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with id " + userId)
                );


        if (!post.getUser().getUserId().equals(user.getUserId())) {
            throw new UnauthorizedException(
                    "You are not allowed to delete this post"
            );
        }

        postRepository.deleteById(postId);
    }


    // Helper method (inside same class)
    private PostResponseDto mapToResponse(Post post) {

        UserRequestDto userDto = new UserRequestDto();
        userDto.setUserName(post.getUser().getUserName());
        userDto.setUserEmail(post.getUser().getUserEmail());

        PostResponseDto dto = new PostResponseDto();
        dto.setId(post.getPostId());
        dto.setTitle(post.getPostTitle());
        dto.setContent(post.getPostContent());
        dto.setAuthor(userDto);

        return dto;
    }
}
