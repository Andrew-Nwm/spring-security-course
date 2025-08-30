package com.andrew.spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/greeting")
public class GreetingController {

    @GetMapping("/sayHelloPublic")
    public String SayHello(){
        return "Hello from API andrew";
    }

    @GetMapping("/sayHelloProtected")
    public String SayHelloProtected(){
        return "Hello from API andrew protected";
    }


}
