package com.example.companymanagement.controller;

import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.request.ChatbotRequest;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.services.ChatbotService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://company-admin-dashboard-mysql.up.railway.app"
})
@RestController
@RequestMapping("api/v1/chatbot")
@RequiredArgsConstructor
public class ChatbotController {

    private final ChatbotService chatbotService;

    // ================= ADD CHATBOT =================
    @PostMapping(value = "/company/{cId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Response> addChatbot(
            @PathVariable("cId") long companyId,
            @ModelAttribute ChatbotRequest chatbotRequest,
            @RequestPart(value = "avatar", required = false) MultipartFile avatar){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        chatbotService.addChatbotUnderCompany(companyId, chatbotRequest, avatar)
                ),

                HttpStatus.CREATED
        );
    }

    // ================= GET ALL CHATBOTS =================
    // THIS IS CHANGE
    @GetMapping
    public ResponseEntity<Response> getChatbots(HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        chatbotService.getAllChatbots(request)
                ),

                HttpStatus.OK
        );
    }

    // ================= GET CHATBOT BY COMPANY & CHATBOT ID =================
    // THIS IS CHANGE
    @GetMapping("/company/{cId}/chatbot/{chatbotId}")
    public ResponseEntity<Response> getChatbotByCompanyIdAndChatbotId(
            @PathVariable("cId") long companyId,
            @PathVariable("chatbotId") long chatbotId,
            HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        chatbotService.getChatbotByCompanyAndChatbotId(companyId, chatbotId, request)
                ),

                HttpStatus.OK
        );
    }

    // ================= UPDATE CHATBOT =================
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Response> updateChatbot(
            @PathVariable("id") long chatbotId,
            @ModelAttribute ChatbotRequest chatbotRequest,
            @RequestPart(value = "avatar", required = false) MultipartFile avatar){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        chatbotService.updateChatbotById(chatbotId, chatbotRequest, avatar)
                ),

                HttpStatus.OK
        );
    }

    // ================= DELETE CHATBOT =================
    @DeleteMapping("/company/{cId}/chatbot/{chatbotId}")
    public ResponseEntity<Response> deleteChatbotById(
            @PathVariable("cId") long companyId,
            @PathVariable("chatbotId") long chatbotId){

        chatbotService.deleteChatbotByCompanyIdAndChatbotId(companyId, chatbotId);

        return new ResponseEntity<>(

                ResponseConvertor.convert("Chatbot Deleted Successfully"),
                HttpStatus.OK
        );
    }
}
