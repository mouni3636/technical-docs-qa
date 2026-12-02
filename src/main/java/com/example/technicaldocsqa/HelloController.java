package com.example.technicaldocsqa;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

    @GetMapping("/api/health")
    public String health() {
        return "Technical Docs Q&A API is running";
    }
}