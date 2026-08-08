package com.aisearchdoc.backend.controller;



import com.aisearchdoc.backend.entity.user;
import com.aisearchdoc.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public user saveUser(@RequestBody user user) {
        return userService.saveUser(user);
    }

    @GetMapping
    public List<user> getAllUsers() {
        return userService.getAllUsers();
    }
}