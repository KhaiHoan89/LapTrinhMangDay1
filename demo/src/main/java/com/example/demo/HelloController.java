package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String sayHello() {
        return "<h1 style='text-align: center; margin-top: 50px; color: #2c3e50;'>CHÀO CÁC BẠN</h1>";
    }
}