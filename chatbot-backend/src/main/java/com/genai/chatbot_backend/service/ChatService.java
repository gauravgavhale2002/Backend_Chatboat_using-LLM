package com.genai.chatbot_backend.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.genai.chatbot_backend.entity.ChatHistory;
import com.genai.chatbot_backend.repository.ChatHistoryRepository;

@Service
public class ChatService {

     private final ChatHistoryRepository repo;
     private final RestTemplate restTemplate = new RestTemplate();

   /*   public ChatService(ChatHistoryRepository repo) {
        this.repo = repo;
    }*/

   /*  public String getReply(String message) {
        return "Service working. You said: " + message;

    }*/

    /*public String getReply(String message) {
        String reply = "Temporary reply for: " + message;

        ChatHistory history = new ChatHistory();
        history.setUserMessage(message);
        history.setBotReply(reply);
        history.setTimestamp(LocalDateTime.now());

        repo.save(history);

        return reply;
    }*/

     



   

    public ChatService(ChatHistoryRepository repo) {
        this.repo = repo;
    }

    public String getReply(String message) {

        Map<String, Object> body;
         body = new HashMap<>();
        body.put("model", "llama3");
        body.put("prompt", message);
        body.put("stream", false);

        Map response = restTemplate.postForObject(
                "http://localhost:11434/api/generate",
                body,
                Map.class
        );

        String reply = response.get("response").toString();

        ChatHistory history = new ChatHistory();
        history.setUserMessage(message);
        history.setBotReply(reply);
        history.setTimestamp(LocalDateTime.now());

        repo.save(history);

        return reply;
    }
}


