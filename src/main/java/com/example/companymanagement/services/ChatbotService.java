package com.example.companymanagement.services;

import com.example.companymanagement.entity.Chatbot;
import com.example.companymanagement.entity.Company;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.ChatbotMapper;
import com.example.companymanagement.repository.ChatbotRepository;
import com.example.companymanagement.repository.CompanyRepository;
import com.example.companymanagement.request.ChatbotRequest;
import com.example.companymanagement.response.ChatbotResponse;
import com.example.companymanagement.utility.ObjectMapperUtilis;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatbotService {

    private final ChatbotRepository chatbotRepository;
    private final CompanyRepository companyRepository;
    private final ChatbotMapper chatbotMapper;

    private static final String UPLOAD_DIR = "uploads/chatbots";

    // ================= ADD CHATBOT =================
    public ChatbotResponse addChatbotUnderCompany(long companyId,
                                                  ChatbotRequest chatbotRequest,
                                                  MultipartFile avatar){

        log.info("[ChatbotService] [addChatbotUnderCompany] :: companyId :: {} :: Request :: {}",
                companyId, ObjectMapperUtilis.writeValueAsString(chatbotRequest));

        Company company = findCompanyById(companyId);

        Chatbot chatbot = chatbotMapper.mapRequestToEntity(chatbotRequest);
        chatbot.setCompany(company);

        if (avatar != null && !avatar.isEmpty()) {
            chatbot.setAvatarUrl(saveAvatar(avatar));
        }

        try{
            chatbot = chatbotRepository.save(chatbot);
        }catch (Exception ex){
            throw new SystemException();
        }

        return chatbotMapper.mapEntityToResponse(chatbot);
    }

    // ================= GET ALL =================
    // THIS IS CHANGE
    public List<ChatbotResponse> getAllChatbots(HttpServletRequest request){

        String role = (String) request.getAttribute("role");
        Long companyId = (Long) request.getAttribute("companyId");

        List<Chatbot> chatbotList = new LinkedList<>();

        try{
            chatbotList = chatbotRepository.findAll();
        }catch (Exception ex){
            throw new SystemException();
        }

        if("ADMIN".equals(role)){
            return chatbotMapper.mapEntitiesToResponses(chatbotList);
        }

        if("CLIENT".equals(role)){
            List<Chatbot> filtered = chatbotList.stream()
                    .filter(chatbot -> chatbot.getCompany() != null
                            && chatbot.getCompany().getId().equals(companyId))
                    .toList();

            return chatbotMapper.mapEntitiesToResponses(filtered);
        }

        throw new ResourceFoundException("Unauthorized");
    }

    // ================= GET BY COMPANY + ID =================
    // THIS IS CHANGE
    public ChatbotResponse getChatbotByCompanyAndChatbotId(long companyId,
                                                           long chatbotId,
                                                           HttpServletRequest request){

        String role = (String) request.getAttribute("role");
        Long loggedInCompanyId = (Long) request.getAttribute("companyId");

        if("CLIENT".equals(role) && !companyIdEquals(companyId, loggedInCompanyId)){
            throw new ResourceFoundException("You are not allowed to access this chatbot");
        }

        if(!"ADMIN".equals(role) && !"CLIENT".equals(role)){
            throw new ResourceFoundException("Unauthorized");
        }

        Chatbot chatbot = findChatbotByCompanyAndChatbotId(companyId, chatbotId);

        return chatbotMapper.mapEntityToResponse(chatbot);
    }

    // ================= UPDATE =================
    public ChatbotResponse updateChatbotById(long chatbotId,
                                             ChatbotRequest chatbotRequest,
                                             MultipartFile avatar){

        log.info("ChatbotId :: {} :: Request :: {}",
                chatbotId, ObjectMapperUtilis.writeValueAsString(chatbotRequest));

        Chatbot chatbot = findChatbotById(chatbotId);

        chatbotMapper.updateRequestToEntity(chatbot, chatbotRequest);

        if (avatar != null && !avatar.isEmpty()) {
            chatbot.setAvatarUrl(saveAvatar(avatar));
        }

        try{
            chatbotRepository.save(chatbot);
        }catch (Exception ex){
            throw new SystemException();
        }

        return chatbotMapper.mapEntityToResponse(chatbot);
    }

    // ================= DELETE =================
    public void deleteChatbotByCompanyIdAndChatbotId(long companyId, long chatbotId){

        Chatbot chatbot = findChatbotByCompanyAndChatbotId(companyId, chatbotId);

        try{
            chatbotRepository.delete(chatbot);
        }catch (Exception ex){
            throw new SystemException();
        }

    }

    private String saveAvatar(MultipartFile file){
        try{
            Path uploadPath = Paths.get(UPLOAD_DIR);

            if(!Files.exists(uploadPath)){
                Files.createDirectories(uploadPath);
            }

            String originalFileName = file.getOriginalFilename();
            String extension = "";

            if(originalFileName != null && originalFileName.contains(".")){
                extension = originalFileName.substring(originalFileName.lastIndexOf("."));
            }

            String fileName = UUID.randomUUID() + extension;
            Path filePath = uploadPath.resolve(fileName);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return "/uploads/chatbots/" + fileName;

        }catch (IOException ex){
            throw new SystemException();
        }
    }

    private Company findCompanyById(long id){

        Optional<Company> company;

        try{
            company = companyRepository.findById(id);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(company.isEmpty()){
            throw new ResourceFoundException("Company Not Found");
        }

        return company.get();
    }

    private Chatbot findChatbotById(long id){

        Optional<Chatbot> chatbot;

        try{
            chatbot = chatbotRepository.findById(id);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(chatbot.isEmpty()){
            throw new ResourceFoundException("Chatbot Not Found");
        }

        return chatbot.get();
    }

    private Chatbot findChatbotByCompanyAndChatbotId(long companyId, long chatbotId){

        Chatbot chatbot = findChatbotById(chatbotId);

        if(chatbot.getCompany() == null || !chatbot.getCompany().getId().equals(companyId)){
            throw new ResourceFoundException("Chatbot does not belong to this company");
        }

        return chatbot;
    }

    // THIS IS CHANGE
    private boolean companyIdEquals(long pathCompanyId, Long loggedInCompanyId){
        return loggedInCompanyId != null && Long.valueOf(pathCompanyId).equals(loggedInCompanyId);
    }
}
