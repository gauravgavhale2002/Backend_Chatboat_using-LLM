package com.genai.chatbot_backend.controller;


import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genai.chatbot_backend.service.ChatService;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin
public class ChatController {

     private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

     /*  @PostMapping
    public String chat(@RequestBody Map<String, String> request) {
        return "Backend working. Message received: " + request.get("message");
    }*/

    @PostMapping
    public String chat(@RequestBody Map<String, String> request) {
        return chatService.getReply(request.get("message"));
    }
}
