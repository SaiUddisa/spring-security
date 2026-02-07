package com.example.saiuddisa.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.example.saiuddisa.dto.request.CreateUserRequest;
import com.example.saiuddisa.dto.response.UserResponse;
import com.example.saiuddisa.service.UserService;

@RestController
@RequestMapping()
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/public/{name}")
    String sayHi(@PathVariable("name") String name) {
        return userService.sayHi(name);
    }

    @PostMapping("/create")
    UserResponse createUser(@RequestBody CreateUserRequest request) {
        return userService.create(request);
    }

    // @PostMapping("/login")

}
