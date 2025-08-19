package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping("/home")
    public String home() {
        return "Welcome to public home";
    }

    @GetMapping("/secure")
    public String secure() {
        return "This is a secure endpoint";
    }
}
