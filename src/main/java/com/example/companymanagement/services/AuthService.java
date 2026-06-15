package com.example.companymanagement.services;

import com.example.companymanagement.entity.Client;
import com.example.companymanagement.entity.Employee;
import com.example.companymanagement.entity.Module;
import com.example.companymanagement.entity.Otp;
import com.example.companymanagement.entity.Permission;
import com.example.companymanagement.entity.User;
import com.example.companymanagement.entity.UserMapper;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.AuthMapper;
import com.example.companymanagement.repository.ClientRepository;
import com.example.companymanagement.repository.EmployeeRepository;
import com.example.companymanagement.repository.ModuleRepository;
import com.example.companymanagement.repository.OtpRepository;
import com.example.companymanagement.repository.PermissionRepository;
import com.example.companymanagement.repository.UserMapperRepository;
import com.example.companymanagement.repository.UserRepository;
import com.example.companymanagement.request.LoginRequest;
import com.example.companymanagement.request.ResetPasswordRequest;
import com.example.companymanagement.response.LoginResponse;
import com.example.companymanagement.security.JwtUtil;
import com.example.companymanagement.utility.ObjectMapperUtilis;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final AuthMapper authMapper;
    private final EmailService emailService;
    private final JwtUtil jwtUtil;
    private final UserMapperRepository userMapperRepository;
    private final ModuleRepository moduleRepository;
    private final PermissionRepository permissionRepository;
    private final ClientRepository clientRepository;
    private final EmployeeRepository employeeRepository;

    // ================= LOGIN =================
    public LoginResponse login(LoginRequest loginRequest){

        log.info("[AuthService] [login] :: Request :: {}",
                ObjectMapperUtilis.writeValueAsString(loginRequest));

        User user = findUserByEmail(loginRequest.getEmail());

        if(user.getPassword() == null){
            throw new ResourceFoundException("Password not set for this user");
        }

        if(!loginRequest.getPassword().equals(user.getPassword())){
            throw new ResourceFoundException("Invalid Password");
        }

        if(user.getRole() == null){
            throw new ResourceFoundException("Role not assigned to user");
        }

        ensureUserMappings(user);

        Long companyId = null;
        Long clientId = null;
        Long employeeId = null;
        String companyName = null;

        if("CLIENT".equalsIgnoreCase(user.getRole().getName())){

            clientId = user.getClientId();

            if(clientId != null){
                Client client = findClientById(clientId);

                if(client.getCompany() != null){
                    companyId = client.getCompany().getId();
                    companyName = client.getCompany().getName();
                }
            }
        }
        else if("EMPLOYEE".equalsIgnoreCase(user.getRole().getName())){

            employeeId = user.getEmployeeId();

            if(employeeId != null){
                Employee employee = findEmployeeById(employeeId);

                if(employee.getCompany() != null){
                    companyId = employee.getCompany().getId();
                    companyName = employee.getCompany().getName();
                }
            }
        }

        String token = jwtUtil.generateToken(
                user.getId(),
                user.getEmail(),
                user.getRole().getName(),
                companyId,
                clientId,
                employeeId
        );

        LoginResponse response = authMapper.mapEntityToLoginResponse(user);
        response.setToken(token);
        response.setCompanyId(companyId);
        response.setClientId(clientId);
        response.setEmployeeId(employeeId);
        response.setCompanyName(companyName);

        return response;
    }


    // ================= FORGOT PASSWORD =================
    @Transactional
    public String forgotPassword(String email){

        log.info("[AuthService] [forgotPassword] :: Email :: {}", email);

        findUserByEmail(email);

        String otpValue = generateOtp();

        otpRepository.deleteByEmail(email);

        Otp otp = authMapper.mapEmailToOtpEntity(email , otpValue);
        otp.setExpiryTime(LocalDateTime.now().plusMinutes(1));

        try{
            otpRepository.save(otp);
        }catch (Exception ex){
            throw new SystemException();
        }

        emailService.sendOtp(email , otpValue);

        log.info("OTP Generated :: {}", otpValue);

        return "OTP Sent Successfully";
    }

    // ================= VERIFY OTP =================
    public String verifyOtp(String email , String otpValue){

        log.info("Email :: {} :: OTP :: {}", email , otpValue);

        Otp otp = findOtpByEmail(email);

        if(LocalDateTime.now().isAfter(otp.getExpiryTime())){
            throw new ResourceFoundException("OTP Expired");
        }

        if(!otp.getOtp().equals(otpValue)){
            throw new ResourceFoundException("Invalid OTP");
        }

        return "OTP Verified Successfully";
    }

    // ================= RESEND OTP =================
    @Transactional
    public String resendOtp(String email){

        findUserByEmail(email);

        String otpValue = generateOtp();

        otpRepository.deleteByEmail(email);

        Otp otp = authMapper.mapEmailToOtpEntity(email , otpValue);
        otp.setExpiryTime(LocalDateTime.now().plusMinutes(1));

        try{
            otpRepository.save(otp);
        }catch (Exception ex){
            throw new SystemException();
        }

        emailService.sendOtp(email , otpValue);

        log.info("Resend OTP :: {}", otpValue);

        return "OTP Resent Successfully";
    }

    // ================= RESET PASSWORD =================
    public String resetPassword(ResetPasswordRequest request){

        log.info("[AuthService] [resetPassword] :: Request :: {}",
                ObjectMapperUtilis.writeValueAsString(request));

        User user = findUserByEmail(request.getEmail());

        user.setPassword(request.getNewPassword());

        try{
            userRepository.save(user);
        }catch (Exception ex){
            throw new SystemException();
        }

        return "Password Reset Successfully";
    }

    // ================= PRIVATE METHODS =================
    private User findUserByEmail(String email){

        Optional<User> user;

        try{
            user = userRepository.findByEmail(email);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(user.isEmpty()){
            throw new ResourceFoundException("User Not Found");
        }

        return user.get();
    }

    private Otp findOtpByEmail(String email){

        Optional<Otp> otp;

        try{
            otp = otpRepository.findByEmail(email);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(otp.isEmpty()){
            throw new ResourceFoundException("OTP Not Found");
        }

        return otp.get();
    }

    private Client findClientById(Long clientId){

        Optional<Client> client;

        try{
            client = clientRepository.findById(clientId);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(client.isEmpty()){
            throw new ResourceFoundException("Client Not Found");
        }

        return client.get();
    }

    private Employee findEmployeeById(Long employeeId){

        Optional<Employee> employee;

        try{
            employee = employeeRepository.findById(employeeId);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(employee.isEmpty()){
            throw new ResourceFoundException("Employee Not Found");
        }

        return employee.get();
    }

    private String generateOtp(){
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    private void ensureUserMappings(User user){

        if(user.getId() == null || user.getRole() == null){
            return;
        }

        if(!"ADMIN".equalsIgnoreCase(user.getRole().getName())){
            return;
        }

        List<Module> moduleList;
        List<Permission> permissionList;

        try{
            moduleList = moduleRepository.findAll();
            permissionList = permissionRepository.findAll();
        }catch (Exception ex){
            throw new SystemException();
        }

        for(Module module : moduleList){
            for(Permission permission : permissionList){

                boolean exists;

                try{
                    exists = userMapperRepository.existsByUserIdAndModuleIdAndPermissionId(
                            user.getId(),
                            module.getId(),
                            permission.getId()
                    );
                }catch (Exception ex){
                    throw new SystemException();
                }

                if(!exists){
                    UserMapper userMapper = new UserMapper();
                    userMapper.setUserId(user.getId());
                    userMapper.setModuleId(module.getId());
                    userMapper.setPermissionId(permission.getId());

                    try{
                        userMapperRepository.save(userMapper);
                    }catch (Exception ex){
                        throw new SystemException();
                    }
                }
            }
        }
    }
}
