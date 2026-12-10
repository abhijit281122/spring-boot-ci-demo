package com.hello_world.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    @GetMapping("/")
    public String hello() {
        return "Hello from CI/CD pipeline using Spring Boot and AWS";
    }

    @GetMapping("/{name}")
    public String greet(@PathVariable String name) {
        return "Hi " + name + " welcome to Openshift deployment";
    }
}
