package com.example.saiuddisa.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {
    private String status;
    private String token;
    private String message;
}
