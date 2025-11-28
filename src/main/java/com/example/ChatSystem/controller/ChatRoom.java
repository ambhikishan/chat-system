package com.example.ChatSystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatRoom {
    @GetMapping("/")
    public String htmlFile()
    {
        return "index";
    }
}
