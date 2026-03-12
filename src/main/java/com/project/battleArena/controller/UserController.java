package com.project.battleArena.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.battleArena.dto.RegisterRequestDTO;
import com.project.battleArena.dto.RegisterResponseDTO;
import com.project.battleArena.service.UsersService;

@RestController
public class UserController {
    
    @Autowired
    private UsersService usersService;

    @PostMapping("/register")
    public RegisterResponseDTO registerUser(@RequestBody RegisterRequestDTO registerRequestDTO) {
        return usersService.registerUser(registerRequestDTO);
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest loginRequest) {
        return usersService.loginUser(loginRequestDTO);
    }
}