package com.btc.socialmedia.repository;


import com.btc.socialmedia.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (useful for future authentication)
    Optional<User> findByUserEmail(String email);

    // Find user by username
    Optional<User> findByUserName(String username);

    // Check if email exists
    boolean existsByUserEmail(String email);

    boolean existsByUserPassword(String password);

    // Check if username exists
    boolean existsByUserName(String username);
    Page<User> findByUserNameStartingWithIgnoreCase(
            String userName,
            Pageable pageable
    );


    @Query("""
       SELECT u FROM User u
       LEFT JOIN FETCH u.userPosts
       WHERE u.userId = :id
       """)
    Optional<User> findUserWithPosts(@Param("id") Long id);
}

