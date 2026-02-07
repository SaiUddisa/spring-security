package com.example.saiuddisa.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.saiuddisa.dto.request.CreateUserRequest;
import com.example.saiuddisa.dto.response.UserResponse;
import com.example.saiuddisa.entity.User;
import com.example.saiuddisa.repository.UserRepo;

@Service
public class UserService {
    private final UserRepo repo;

    public UserService(UserRepo repo) {
        this.repo = repo;
    }

    public String sayHi(String name) {
        return "Hai " + name + " I am your service";
    }

    public UserResponse create(CreateUserRequest request) {
        UserResponse response = new UserResponse();
        // check if user exits
        Optional<User> check = repo.findByEmail(request.getEmail());
        if (check.isPresent()) {
            User user = check.get();
            response.setStatus("fail");
            response.setMessage("user alredy exist his name " + user.getFirstName() + " " + user.getLastName());
            return response;
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setRole("USER");

        User saved = repo.save(user);

        response.setStatus("success");
        response.setMessage("User Created Successfully with ID " + saved.getUserId());
        return response;

    }

}
