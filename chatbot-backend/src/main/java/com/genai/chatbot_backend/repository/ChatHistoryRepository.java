package com.genai.chatbot_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genai.chatbot_backend.entity.ChatHistory;

public interface ChatHistoryRepository extends JpaRepository<ChatHistory, Long> {

    
}
