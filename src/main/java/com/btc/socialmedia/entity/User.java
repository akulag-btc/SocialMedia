package com.btc.socialmedia.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.List;

@Entity  // marks the class as the JPA entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_email","user_password"})
}) // used when the class name != table name
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {

    @Id // primary value must have one
    @GeneratedValue(strategy = GenerationType.IDENTITY) // no, it will take default value as the 1
    @Column(name = "user_id")
    private Long userId;

    @NotBlank
    @Column(name = "user_name",nullable = false, length = 50)
    private String userName;

    @NotBlank
    @Email
    @Column(name = "user_email", nullable = false, length = 100, unique = true)

    private String userEmail;

    @JsonProperty
    @CreationTimestamp
    @Column(name = "user_created_at", nullable = false)
    private  LocalDateTime userCreatedAt;

    @JsonIgnore // to get out of infinite loop and to tell to not include this in json response and also hides sensitive data in response , avoid lazy initialization
//    @JsonManagedReference / @JsonBackReference can use this instead of the above one
    @OneToMany( mappedBy = "user", cascade = CascadeType.ALL)

    private List<Post> userPosts;
//    CascadeType.PERSIST - Saving parent also saves child
//    CascadeType.MERGE - Updating parent updates child ,❌ No save / delete cascade
//    CascadeType.REMOVE - Deleting parent deletes child,❌ No save cascade
//    CascadeType.REFRESH - Reloads child when parent is refreshed
//    CascadeType.DETACH - Detaches child from persistence context


    @Column(name = "user_password", nullable = false)
    private String userPassword;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "user_logged_In", nullable = false)
    private Boolean userLoggedIn = false;
    @Column(name = "user_photo")
    private String userPhoto;
    @Column(name = "user_account_type", nullable = false)
    private String userAccountType;
    @Column(name = "user_opted", nullable = false)
    private String userOpted;
    @Column(name = "user_gender")
    private String userGender;

}
