package com.btc.socialmedia.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "posts")

public class Post {

    @Id
    @Column(name = "post_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;

    @NotBlank
    @Size(min = 5, max = 150)
    @Column(name = "post_title", nullable = false, length = 150)
    private String postTitle;

    @NotBlank
    @Size(min = 10, max = 5000)
    @Column(name = "post_content",nullable = false, length = 5000)
    private String postContent;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @CreationTimestamp
    @Column(name = "post_created_at",nullable = false)
    private LocalDateTime postCreatedAt;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @UpdateTimestamp
    @Column(name = "post_update_at",nullable = false)
    private LocalDateTime postUpdatedAt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false) // join specifies foreign key , nullable = false tells foreign key can nt be null in database, makes mandatory
//    if nullable = true then foreign key can be null , makes relation optional
    private User user;


}

