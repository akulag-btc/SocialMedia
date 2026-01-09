package com.btc.socialmedia.repository;

import com.btc.socialmedia.entity.Post;
import com.btc.socialmedia.entity.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    // Find posts by user (one user in your case)
    List<Post> findByUser(User user);

    // Pagination support
    Page<Post> findByUser(User user, Pageable pageable);

    // Search posts by title containing keyword
    Page<Post> findByPostTitleContainingIgnoreCase(String keyword, Pageable pageable);

    Page<Post> findByUserUserId(Long userId, Pageable pageable);
}
