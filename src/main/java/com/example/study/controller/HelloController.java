package com.example.study.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("message", "Hello, Spring Boot!");
    }

    @GetMapping("/hello")
    public Map<String, String> hello(@RequestParam(defaultValue = "Spring Boot") String name) {
        return Map.of("message", "Hello, " + name + "!");
    }
}
