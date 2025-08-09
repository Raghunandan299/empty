package com.example.spring_hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
public class HelloController {
    @GetMapping("/")
    public String nhello(){
    return "Hello World from spring boot!";
    }
}
