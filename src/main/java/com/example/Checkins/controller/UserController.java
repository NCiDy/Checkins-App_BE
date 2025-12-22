package main.java.com.example.Checkins.controller;

import main.java.com.example.Checkins.entity.User;
import main.java.com.example.Checkins.service.UserService;
import main.java.com.example.Checkins.common.response.ApiResponse;
import main.java.com.example.Checkins.dto.response.UserResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getUser(@PathVariable int id) {
        User user = userService.getUserById(id);
        UserResponse response = UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .build();
        return ApiResponse.success("200", "Success", response);
    }
}
