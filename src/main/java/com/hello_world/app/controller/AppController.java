package com.hello_world.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    @GetMapping("/")
    public String hello() {
        return "Hello from CI/CD pipeline using Spring Boot and AWS";
    }
}
