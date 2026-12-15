package com.circleup.login.service;

import com.circleup.login.dto.LoginRequest;
import com.circleup.login.dto.LoginResponse;
import com.circleup.login.dto.TokenVerificationResponse;
import com.circleup.login.model.AuthUser;
import com.circleup.login.provider.UserProvider;
import io.jsonwebtoken.JwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    @Autowired
    private UserProvider userprov;
    private PasswordEncoder passwordEncoder;
    private JwtService jwtService;

    public LoginService(UserProvider userprov, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userprov = userprov;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
    public LoginResponse login(LoginRequest request){
        AuthUser user=userprov.findByEmail(request.getEmail()).orElseThrow(()->new BadCredentialsException("Invalid email or password"));

        if(!passwordEncoder.matches(request.getPassword(),user.getPasswordHash())){
            throw new BadCredentialsException("INvalid email or password");

        }
        String token = jwtService.generateToken(user);
        LoginResponse response=new LoginResponse();
        response.setUserId(user.getUserId());
        response.setToken(token);
        response.setTokenType("Bearer");
        response.setExpiration(3600L);
        System.out.println("LoginService reached");
        return response;
    }
    public TokenVerificationResponse verifyToken(String token) {
        try {
            if (!jwtService.validateToken(token)) {
                return new TokenVerificationResponse(false, null, "INvalid or expired token");
            }
            String userId = jwtService.extracyUserId(token);
            if (userId == null || userId.isBlank()) {
                return new TokenVerificationResponse(false, null, "Invalid user identity");

            }
            return new TokenVerificationResponse(true,userId, "Token is verified");
        } catch (JwtException | IllegalArgumentException ex) {
            return new TokenVerificationResponse(false, null, "Invalid or expired Token");
        }
    }

}
