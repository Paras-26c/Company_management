package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Chatbot;
import com.example.companymanagement.request.ChatbotRequest;
import com.example.companymanagement.response.ChatbotResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class ChatbotMapper {

    public Chatbot mapRequestToEntity(ChatbotRequest chatbotRequest){
        return updateRequestToEntity(null, chatbotRequest);
    }

    public Chatbot updateRequestToEntity(Chatbot chatbot, ChatbotRequest chatbotRequest){
        if (Objects.isNull(chatbot)) {
            chatbot = new Chatbot();
        }

        if (Objects.nonNull(chatbotRequest)) {
            chatbot.setBotName(chatbotRequest.getBotName());
            chatbot.setDescription(chatbotRequest.getDescription());
            chatbot.setClientId(chatbotRequest.getClientId());

            // THIS IS CHANGE (optional direct avatarUrl support)
            if (Objects.nonNull(chatbotRequest.getAvatarUrl())
                    && !chatbotRequest.getAvatarUrl().isBlank()) {
                chatbot.setAvatarUrl(chatbotRequest.getAvatarUrl());
            }
        }

        return chatbot;
    }

    public ChatbotResponse mapEntityToResponse(Chatbot chatbot){
        return updateEntityToResponse(null, chatbot);
    }

    public ChatbotResponse updateEntityToResponse(ChatbotResponse chatbotResponse, Chatbot chatbot){
        if (Objects.isNull(chatbotResponse)) {
            chatbotResponse = new ChatbotResponse();
        }

        if (Objects.nonNull(chatbot)) {
            chatbotResponse.setId(chatbot.getId());
            chatbotResponse.setBotName(chatbot.getBotName());
            chatbotResponse.setDescription(chatbot.getDescription());
            chatbotResponse.setAvatarUrl(chatbot.getAvatarUrl());

            if (Objects.nonNull(chatbot.getCompany())) {
                chatbotResponse.setCompanyId(chatbot.getCompany().getId());
                chatbotResponse.setCompanyName(chatbot.getCompany().getName());
            }
        }

        return chatbotResponse;
    }

    public List<ChatbotResponse> mapEntitiesToResponses(List<Chatbot> chatbotList){
        return updateEntitiesToResponses(null, chatbotList);
    }

    public List<ChatbotResponse> updateEntitiesToResponses(List<ChatbotResponse> chatbotResponses,
                                                           List<Chatbot> chatbotList){
        if (Objects.isNull(chatbotResponses)) {
            chatbotResponses = new LinkedList<>();
        }

        if (Objects.nonNull(chatbotList)) {
            for (Chatbot chatbot : chatbotList) {
                chatbotResponses.add(mapEntityToResponse(chatbot));
            }
        }

        return chatbotResponses;
    }
}
