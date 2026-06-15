package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Otp;
import com.example.companymanagement.entity.User;
import com.example.companymanagement.response.LoginResponse;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class AuthMapper {

    // ================= EMAIL + OTP -> OTP ENTITY =================
    public Otp mapEmailToOtpEntity(String email , String otpValue){
        return updateEmailToOtpEntity(null , email , otpValue);
    }

    public Otp updateEmailToOtpEntity(Otp otp , String email , String otpValue){

        if(Objects.isNull(otp)){
            otp = new Otp();
        }

        otp.setEmail(email);
        otp.setOtp(otpValue);

        return otp;
    }

    // ================= USER ENTITY -> LOGIN RESPONSE =================
    public LoginResponse mapEntityToLoginResponse(User user){
        return updateEntityToLoginResponse(null , user);
    }

    public LoginResponse updateEntityToLoginResponse(LoginResponse loginResponse , User user){

        if(Objects.isNull(loginResponse)){
            loginResponse = new LoginResponse();
        }

        if(Objects.nonNull(user)){
            loginResponse.setUserId(user.getId());
            loginResponse.setEmail(user.getEmail());

            // THIS IS CHANGE
            if(Objects.nonNull(user.getRole())){
                loginResponse.setRole(user.getRole().getName());
            }
        }

        return loginResponse;
    }
}
