package com.project1.Greet_API.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


import static org.slf4j.LoggerFactory.*;

@RestController
public class GreetController {
    private static final Logger logger = LoggerFactory.getLogger(GreetController.class);
    @GetMapping("/greet")
    public String greetMsg(){
        logger.info("inside greet message method...");
        return "good morning!";
    }
}
