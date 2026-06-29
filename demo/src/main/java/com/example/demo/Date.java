package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController

public class Date {
    @GetMapping("/date")
    public String getDate() {
        return "29-06-2026";
    }
}
