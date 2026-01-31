package com.rotest.spring_security_01.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping
    public String hello(
            HttpServletRequest request
    ){
        return "Hello, Welcome to spring security firs class, " + request.getSession().getId();
    }
}
