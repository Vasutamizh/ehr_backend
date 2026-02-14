package com.project.controller;


import org.springframework.web.bind.annotation.*;

import com.project.models.User;
import com.project.service.UserService;


@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@RequestParam String username,
                         @RequestParam String role) throws Exception {
        return userService.register(username, role);
    }
}
