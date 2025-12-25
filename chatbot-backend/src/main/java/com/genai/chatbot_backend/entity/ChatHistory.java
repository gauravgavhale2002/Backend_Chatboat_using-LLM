package com.genai.chatbot_backend.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ChatHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userMessage;

    @Column(length = 5000)
    private String botReply;

    private LocalDateTime timestamp;

    // getters setters
    public Long getId() { return id; }
    public String getUserMessage() { return userMessage; }
    public String getBotReply() { return botReply; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public void setUserMessage(String userMessage) { this.userMessage = userMessage; }
    public void setBotReply(String botReply) { this.botReply = botReply; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
