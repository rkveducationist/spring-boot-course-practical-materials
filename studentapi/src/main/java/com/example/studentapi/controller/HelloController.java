package com.example.studentapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;

@RestController
public class HelloController {

    @Value("${app.message}")
    private String message;

    @GetMapping("/hello")
    public String sayHello() {
        return message;
    }

    @GetMapping("/student")
    public String student() {
        return "Student API - Initializer Works Successfully!";
    }
}
