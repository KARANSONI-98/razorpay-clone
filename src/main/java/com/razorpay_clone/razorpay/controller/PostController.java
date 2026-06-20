package com.razorpay_clone.razorpay.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PostController
{
    @GetMapping("/")
    public String home()
    {
        return "Hi, I am running";
    }
}
