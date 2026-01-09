package com.btc.socialmedia.controller;

import com.btc.socialmedia.dto.RegisterRequestDto;
import com.btc.socialmedia.dto.UserRequestDto;
import com.btc.socialmedia.entity.User;
import com.btc.socialmedia.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User API", description = "User related APIs")
public class UserController {

    private final UserService userService;

    // ✅ Constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@Valid @RequestBody UserRequestDto dto) {
        return userService.createUser(dto);
    }


//    @GetMapping
//    public Page<User> getAllUsers(@RequestParam int page,
//                                  @RequestParam int size) {
//        return userService.getAllUsers(page, size);
//    }
    @GetMapping("/search")
    public List<User> getUsersByNamePrefix(
            @RequestParam(required = false) String namePrefix,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "userId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {

        return userService.getUsersByNamePrefix(namePrefix, page,size, sortBy,sortDir);
    }

    @GetMapping
    public List<User> getAllUsers(@RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "5") int size,
                                  @RequestParam(defaultValue = "asc") String sortDir) {
        return userService.getAllUsers(page, size, sortDir);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @Valid @RequestBody UserRequestDto dto) {
        return userService.updateUser(id, dto);
    }


    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequestDto dto) {

        String result = userService.register(dto);

        if (result.equals("USER_ALREADY_EXISTS")) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("User already exists. Please login.");
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Registration successful");
    }
}
