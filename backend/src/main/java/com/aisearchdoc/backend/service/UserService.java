package com.aisearchdoc.backend.service;


import com.aisearchdoc.backend.entity.user;
import com.aisearchdoc.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Save User
    public user saveUser(user user) {
        return userRepository.save(user);
    }

    // Get All Users
    public List<user> getAllUsers() {
        return userRepository.findAll();
    }
}
