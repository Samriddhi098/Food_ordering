package com.example.foodie.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller


public class frontController {

    @GetMapping("/home")
    public String front(){
        return "forward:/frontend/index.html";
    }
}
