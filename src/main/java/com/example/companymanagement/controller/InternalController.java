package com.example.companymanagement.controller;

import com.example.companymanagement.entity.Client;
import com.example.companymanagement.repository.ChatbotRepository;
import com.example.companymanagement.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal")
@RequiredArgsConstructor
public class InternalController {

    private final ClientRepository clientRepository;
    private final ChatbotRepository chatbotRepository;

    @GetMapping("/client/by-email")
    public Client getClientByEmail(@RequestParam String email){

        return clientRepository.findAll()
                .stream()
                .filter(c -> c.getEmailId().equals(email))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Client not found"));
    }
    @GetMapping("/bot/by-client/{clientId}")
    public Long getBotIdByClient(@PathVariable Long clientId){

        return chatbotRepository.findByClientId(clientId)
                .orElseThrow(() -> new RuntimeException("Bot not found"))
                .getId();
    }
    @GetMapping("/bot/by-token")
    public Long getBotIdByToken(@RequestParam String token){

        return chatbotRepository.findByBotToken(token)
                .orElseThrow(() -> new RuntimeException("Bot not found"))
                .getId();
    }
}