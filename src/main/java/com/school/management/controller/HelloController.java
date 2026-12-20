package com.school.management.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("Hello from School Management System!");
    }
    @GetMapping("/hello2")
    public ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("Hello2 from School Management System!");
    }
}
