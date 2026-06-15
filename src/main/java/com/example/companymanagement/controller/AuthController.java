package com.example.companymanagement.controller;

import com.example.companymanagement.response.Response;
import com.example.companymanagement.response.SuccessResponse;
import com.example.companymanagement.request.LoginRequest;
import com.example.companymanagement.request.ResetPasswordRequest;
import com.example.companymanagement.response.LoginResponse;
import com.example.companymanagement.services.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://company-admin-dashboard-mysql.up.railway.app"
})
@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // ================= LOGIN =================

    @PostMapping("/login")
    public ResponseEntity<Response> login(@RequestBody LoginRequest loginRequest){

        LoginResponse loginResponse = authService.login(loginRequest);

        return new ResponseEntity<>(

                new Response(
                        new SuccessResponse<>(
                                loginResponse
                        )
                ),

                HttpStatus.OK
        );
    }

    // ================= FORGOT PASSWORD =================

    @PostMapping("/forgot-password")
    public ResponseEntity<Response> forgotPassword(@RequestBody Map<String,String> request){

        String email = request.get("email");

        return new ResponseEntity<>(

                new Response(
                        new SuccessResponse<>(
                                authService.forgotPassword(email)
                        )
                ),

                HttpStatus.OK
        );
    }

    // ================= VERIFY OTP =================

    @PostMapping("/verify-otp")
    public ResponseEntity<Response> verifyOtp(@RequestBody Map<String,String> request){

        String email = request.get("email");
        String otp = request.get("otp");

        return new ResponseEntity<>(

                new Response(
                        new SuccessResponse<>(
                                authService.verifyOtp(email , otp)
                        )
                ),

                HttpStatus.OK
        );
    }

    // ================= RESEND OTP =================

    @PostMapping("/resend-otp")
    public ResponseEntity<Response> resendOtp(@RequestBody Map<String,String> request){

        String email = request.get("email");

        return new ResponseEntity<>(

                new Response(
                        new SuccessResponse<>(
                                authService.resendOtp(email)
                        )
                ),

                HttpStatus.OK
        );
    }

    // ================= RESET PASSWORD =================

    @PostMapping("/reset-password")
    public ResponseEntity<Response> resetPassword(
            @RequestBody ResetPasswordRequest request){

        return new ResponseEntity<>(

                new Response(
                        new SuccessResponse<>(
                                authService.resetPassword(request)
                        )
                ),

                HttpStatus.OK
        );
    }
}
