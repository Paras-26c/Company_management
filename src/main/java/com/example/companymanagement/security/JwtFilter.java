package com.example.companymanagement.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }

        String path = request.getServletPath();
        if(path.startsWith("/api/v1/auth")){
            filterChain.doFilter(request,response);
            return;
        }

        String header = request.getHeader("Authorization");

        if(header != null && header.startsWith("Bearer ")){

            String token = header.substring(7);

            if(jwtUtil.validateToken(token)){

                Number userIdValue = jwtUtil.extractClaim(token, "userId");
                Number companyIdValue = jwtUtil.extractClaim(token, "companyId");
                Number clientIdValue = jwtUtil.extractClaim(token, "clientId");

                // THIS IS CHANGE
                Number employeeIdValue = jwtUtil.extractClaim(token, "employeeId");

                Long userId = userIdValue != null ? userIdValue.longValue() : null;
                Long companyId = companyIdValue != null ? companyIdValue.longValue() : null;
                Long clientId = clientIdValue != null ? clientIdValue.longValue() : null;

                // THIS IS CHANGE
                Long employeeId = employeeIdValue != null ? employeeIdValue.longValue() : null;

                String email = jwtUtil.extractEmail(token);
                String role = jwtUtil.extractClaim(token, "role");

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                email,
                                null,
                                java.util.List.of(
                                        new org.springframework.security.core.authority.SimpleGrantedAuthority(role)
                                )
                        );

                request.setAttribute("userId", userId);
                request.setAttribute("role", role);
                request.setAttribute("companyId", companyId);
                request.setAttribute("clientId", clientId);

                // THIS IS CHANGE
                request.setAttribute("employeeId", employeeId);

                SecurityContextHolder.getContext().setAuthentication(auth);

            }else{
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
        }

        filterChain.doFilter(request,response);
    }
}
