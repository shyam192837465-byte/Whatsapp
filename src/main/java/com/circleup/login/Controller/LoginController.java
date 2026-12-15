package com.circleup.login.Controller;

import com.circleup.login.dto.LoginRequest;
import com.circleup.login.dto.LoginResponse;
import com.circleup.login.dto.TokenVerificationResponse;
import com.circleup.login.service.LoginService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;
    String authorization;

    @PostMapping("/api/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request){

        System.out.println("LoginController reached");
        return loginService.login(request);
    }
    @GetMapping("/api/login/verify")
    public ResponseEntity<String> verifyToken(@RequestHeader(value = "Authorization") String auth) {
        if(auth==null){
            return ResponseEntity.status(401).body("Token is missing");
        }
        else if(!auth.startsWith("Bearer ")){
            return ResponseEntity.status(401).body("Invalid fromat");
        }
        else {
            String token = auth.substring(7);
            if (token.isBlank()) {
                return ResponseEntity.status(401).body("Token cannot be null");
            }
            TokenVerificationResponse response =
                    loginService.verifyToken(token);

            if (response.isValid()){
                return ResponseEntity.ok("THE TOKEN IS VALID");
            }

            return ResponseEntity.status(401).body("TOKEN IS INVALID");
        }

    }


}
