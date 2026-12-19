package com.project1.Welcome_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@EnableDiscoveryClient
public class WelcomeController {
    @Autowired
    private RestTemplate restTemplate;

//    @GetMapping("/welcome")
//    public String welcome(){
//        String msg = "welcome";
//        String greet = restTemplate.getForObject("http://localhost:9091/greet",String.class);
//        return greet + msg;
//    }

    @Autowired
    private GreetFeignClient greetFeignClient;




    @GetMapping("/welcome")
    public String welcome(){
        String msg = "welcome";
        String greet = greetFeignClient.invokeGreetApi();
        return greet + msg;
    }
}
