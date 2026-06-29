package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class LocalDate {
    @GetMapping("/localdate")
    public String getLocalDate() {
        return java.time.LocalDate.now().toString();
    }
}