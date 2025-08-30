package com.zosh.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AuthResponse {

    private String jwt;

    private String message;

    private String role;
}
