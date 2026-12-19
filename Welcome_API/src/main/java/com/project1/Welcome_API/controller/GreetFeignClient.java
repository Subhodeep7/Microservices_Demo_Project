package com.project1.Welcome_API.controller;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "GREET-API")
public interface GreetFeignClient {


    @GetMapping("/greet")
    public String invokeGreetApi();
}
