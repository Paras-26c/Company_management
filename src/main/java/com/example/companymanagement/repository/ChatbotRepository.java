package com.example.companymanagement.repository;

import com.example.companymanagement.entity.Chatbot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChatbotRepository extends JpaRepository<Chatbot, Long> {
    Optional<Chatbot> findByClientId(Long clientId);
    Optional<Chatbot> findByBotToken(String botToken);
}
