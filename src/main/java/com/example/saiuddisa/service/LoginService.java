package com.example.saiuddisa.service;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import com.example.saiuddisa.dto.request.LoginRequest;
import com.example.saiuddisa.dto.response.LoginResponse;
import com.example.saiuddisa.entity.User;
import com.example.saiuddisa.repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final AuthenticationManager authenticationManager;

    public LoginResponse login(LoginRequest request) {

        LoginResponse response = new LoginResponse();

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()));

            response.setStatus("success");
            response.setMessage("Login successful");
            response.setToken("TEMP-TOKEN"); // JWT later
            return response;

        } catch (Exception e) {
            response.setStatus("fail");
            response.setMessage("Invalid email or password");
            response.setToken(null);
            return response;
        }
    }
}
