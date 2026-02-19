package com.tracker.routine_tracker.controller;

import com.tracker.routine_tracker.dto.LoginRequest;
import com.tracker.routine_tracker.dto.RegisterRequest;
import com.tracker.routine_tracker.entity.User;
import com.tracker.routine_tracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return userService.loginUser(request);
    }
}



