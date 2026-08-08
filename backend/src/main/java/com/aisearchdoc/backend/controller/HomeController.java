package com.aisearchdoc.backend.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Welcome to AI Document Search API";
    }

    @GetMapping("/health")
    public String health() {
        return "Backend Running Successfully";
    }
}