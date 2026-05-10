package com.example.checkins.controller;

import com.example.checkins.entity.user.User;
import com.example.checkins.service.UserService;
import com.example.checkins.common.response.ApiResponse;
import com.example.checkins.dto.response.UserResponse;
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
        UserResponse response = new UserResponse(user);
        return ApiResponse.success("200", "Success", response);
    }
}
